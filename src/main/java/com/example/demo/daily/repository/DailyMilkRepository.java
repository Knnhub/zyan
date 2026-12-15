package com.example.demo.daily.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.milk.model.TbcMccsubMilk;

public interface DailyMilkRepository extends JpaRepository<TbcMccsubMilk, Integer> {

	@Query("""
			select new com.example.demo.daily.repository.PeriodAmount(
				coalesce(sum(m.morningAmount), 0.0))
			from TbcMccsubMilk m
			where m.morningDate >= :rangeStart and m.morningDate < :rangeEndExclusive
			""")
	PeriodAmount sumMorning(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);

	@Query("""
			select new com.example.demo.daily.repository.PeriodAmount(
				coalesce(sum(m.eveningAmount), 0.0))
			from TbcMccsubMilk m
			where m.eveningDate >= :rangeStart and m.eveningDate < :rangeEndExclusive
			""")
	PeriodAmount sumEvening(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);
}
