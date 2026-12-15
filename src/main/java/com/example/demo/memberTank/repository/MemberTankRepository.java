package com.example.demo.memberTank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.memberTank.model.TbcMccMember;

public interface MemberTankRepository extends JpaRepository<TbcMccMember, Integer> {

	@Query("""
			select new com.example.demo.memberTank.repository.MemberNameRow(
				center.mccMemberId, center.memberName)
			from TbcMccMember center, TbcMember account
			where center.accountId = account.memberId
				and account.coopId = :coopId
			order by center.mccMemberId
			""")
	List<MemberNameRow> findMembers(@Param("coopId") Integer coopId);

	@Query("""
			select new com.example.demo.memberTank.repository.MemberTankRow(
				center.mccMemberId, tank.tankNumber)
			from TbcMccMember center, TbcMember account, TbcMccMemberTank tank
			where center.accountId = account.memberId
				and account.coopId = :coopId
				and tank.mccMemberId = center.mccMemberId
			order by center.mccMemberId, tank.tankId
			""")
	List<MemberTankRow> findTanks(@Param("coopId") Integer coopId);
}
