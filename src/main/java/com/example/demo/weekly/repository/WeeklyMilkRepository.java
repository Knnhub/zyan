package com.example.demo.weekly.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.milk.model.TbcMccsubMilk;

public interface WeeklyMilkRepository extends JpaRepository<TbcMccsubMilk, Integer> {

	@Query("""
			select new com.example.demo.weekly.repository.DayAmount(
				cast(m.morningDate as LocalDate),
				coalesce(sum(m.morningAmount), 0.0))
			from TbcMccsubMilk m
			where m.morningDate >= :rangeStart and m.morningDate < :rangeEndExclusive
			group by cast(m.morningDate as LocalDate)
			order by cast(m.morningDate as LocalDate)
			""")
	List<DayAmount> sumMorningByDay(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);

	@Query("""
			select new com.example.demo.weekly.repository.DayAmount(
				cast(m.eveningDate as LocalDate),
				coalesce(sum(m.eveningAmount), 0.0))
			from TbcMccsubMilk m
			where m.eveningDate >= :rangeStart and m.eveningDate < :rangeEndExclusive
			group by cast(m.eveningDate as LocalDate)
			order by cast(m.eveningDate as LocalDate)
			""")
	List<DayAmount> sumEveningByDay(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);
}
