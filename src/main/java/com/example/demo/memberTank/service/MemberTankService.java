package com.example.demo.memberTank.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.cooperative.repository.CooperativeRepository;
import com.example.demo.memberTank.json.CooperativeMembers;
import com.example.demo.memberTank.json.MemberTank;
import com.example.demo.memberTank.repository.MemberNameRow;
import com.example.demo.memberTank.repository.MemberTankRepository;
import com.example.demo.memberTank.repository.MemberTankRow;

@Service
public class MemberTankService {

	private final MemberTankRepository memberTankRepository;

	private final CooperativeRepository cooperativeRepository;

	public MemberTankService(MemberTankRepository memberTankRepository, CooperativeRepository cooperativeRepository) {
		this.memberTankRepository = memberTankRepository;
		this.cooperativeRepository = cooperativeRepository;
	}

	public CooperativeMembers members(Integer coopId) {
		if (!cooperativeRepository.existsById(coopId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "cooperative not found");
		}
		Map<Integer, List<String>> tanksByMember = new LinkedHashMap<>();
		for (MemberTankRow row : memberTankRepository.findTanks(coopId)) {
			tanksByMember.computeIfAbsent(row.memberId(), id -> new ArrayList<>()).add(row.tankNumber());
		}
		List<MemberTank> members = new ArrayList<>();
		for (MemberNameRow member : memberTankRepository.findMembers(coopId)) {
			List<String> tanks = tanksByMember.get(member.memberId());
			if (tanks == null || tanks.isEmpty()) {
				members.add(new MemberTank(member.memberId(), member.memberName(), null));
				continue;
			}
			for (String tankNumber : tanks) {
				members.add(new MemberTank(member.memberId(), member.memberName(), tankNumber));
			}
		}
		return new CooperativeMembers(coopId, members);
	}
}
