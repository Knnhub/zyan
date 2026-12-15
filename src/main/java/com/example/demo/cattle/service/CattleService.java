package com.example.demo.cattle.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.cattle.json.CattleCategory;
import com.example.demo.cattle.json.CooperativeCattleCount;
import com.example.demo.cattle.repository.CattleRepository;
import com.example.demo.cattle.repository.CattleTypeTotal;
import com.example.demo.cooperative.repository.CooperativeRepository;

@Service
public class CattleService {

	private static final String LACTATING = "โครีดนม (โคให้นม)";

	private static final String HEIFER = "โคสาว / โคทดแทน";

	private static final String CALF = "ลูกโค (แรกเกิด – หย่านม)";

	private static final String DRY = "โคดราย (โคพักรีด)";

	private static final List<String> TITLES = List.of(LACTATING, HEIFER, CALF, DRY);

	private final CattleRepository cattleRepository;

	private final CooperativeRepository cooperativeRepository;

	public CattleService(CattleRepository cattleRepository, CooperativeRepository cooperativeRepository) {
		this.cattleRepository = cattleRepository;
		this.cooperativeRepository = cooperativeRepository;
	}

	public CooperativeCattleCount countByType(Integer coopId) {
		if (!cooperativeRepository.existsById(coopId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "cooperative not found");
		}
		Map<String, Long> counts = new LinkedHashMap<>();
		for (String title : TITLES) {
			counts.put(title, 0L);
		}
		for (CattleTypeTotal row : cattleRepository.countByType(coopId)) {
			String title = titleFor(row.typeName());
			if (title == null) {
				continue;
			}
			long count = row.count() == null ? 0L : row.count();
			counts.merge(title, count, Long::sum);
		}
		long total = 0L;
		for (long count : counts.values()) {
			total += count;
		}
		List<CattleCategory> categories = new ArrayList<>();
		for (String title : TITLES) {
			long count = counts.get(title);
			double ratio = total == 0L ? 0d : (double) count / total;
			categories.add(new CattleCategory(title, count, ratio, String.format(Locale.US, "%.1f%%", ratio * 100d)));
		}
		return new CooperativeCattleCount(coopId, total, categories);
	}

	private static String titleFor(String typeName) {
		if (typeName == null) {
			return null;
		}
		if (typeName.contains("ลูกโค")) {
			return CALF;
		}
		if (typeName.contains("โคดราย") || typeName.contains("พักรีด")) {
			return DRY;
		}
		if (typeName.contains("โคสาว") || typeName.contains("ทดแทน")) {
			return HEIFER;
		}
		if (typeName.contains("โครีด") || typeName.contains("ให้นม")) {
			return LACTATING;
		}
		return null;
	}
}
