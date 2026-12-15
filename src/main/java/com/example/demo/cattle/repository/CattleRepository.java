package com.example.demo.cattle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.cattle.model.TbdFarmCoop;

public interface CattleRepository extends JpaRepository<TbdFarmCoop, Integer> {

	@Query("""
			select new com.example.demo.cattle.repository.CattleTypeTotal(
				type.cowTypeId, type.cowTypeCode, type.cowTypeName, count(distinct cow.cowId))
			from TbdFarmCoop farmCoop, TbdCow cow, TbdCowType type
			where farmCoop.farmId = cow.farmId
				and cow.cowTypeId = type.cowTypeId
				and farmCoop.coopId = :coopId
				and cow.cowStatus = 0
			group by type.cowTypeId, type.cowTypeCode, type.cowTypeName
			order by type.cowTypeId
			""")
	List<CattleTypeTotal> countByType(@Param("coopId") Integer coopId);
}
