package com.example.demo.notify.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.milk.model.TbcMccsubMilk;

public interface MilkNotifyRepository extends JpaRepository<TbcMccsubMilk, Integer> {

	@Query("""
			select new com.example.demo.notify.repository.MilkPeriodTotal(
				coalesce(sum(m.morningAmount), 0.0),
				count(m))
			from TbcMccsubMilk m
			where m.morningDate >= :rangeStart and m.morningDate < :rangeEndExclusive
			""")
	MilkPeriodTotal sumMorning(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);

	@Query("""
			select new com.example.demo.notify.repository.MilkPeriodTotal(
				coalesce(sum(m.eveningAmount), 0.0),
				count(m))
			from TbcMccsubMilk m
			where m.eveningDate >= :rangeStart and m.eveningDate < :rangeEndExclusive
			""")
	MilkPeriodTotal sumAfternoon(@Param("rangeStart") LocalDateTime rangeStart,
			@Param("rangeEndExclusive") LocalDateTime rangeEndExclusive);
}
