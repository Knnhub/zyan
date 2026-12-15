package com.example.demo.missingMilk.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.cooperative.model.TbCooperative;
import com.example.demo.missingMilk.json.MissingCoop;

public interface MissingMilkRepository extends JpaRepository<TbCooperative, Integer> {

	@Query("""
			select new com.example.demo.missingMilk.json.MissingCoop(
				coop.coopId, coop.coopCode, coop.coopName)
			from TbCooperative coop
			where not exists (
				select milk.milkId
				from TbdFarmCoop farmCoop, TbcCoopFarm link, TbcMccsubMilk milk
				where farmCoop.coopId = coop.coopId
					and link.farmId = farmCoop.farmId
					and milk.memberId = link.memberId
					and (
						(milk.morningDate >= :rangeStart and milk.morningDate < :rangeEndExclusive)
						or (milk.eveningDate >= :rangeStart and milk.eveningDate < :rangeEndExclusive)
					)
			)
			order by coop.coopId
			""")
	List<MissingCoop> findMissing(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);
}
