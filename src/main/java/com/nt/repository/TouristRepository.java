package com.nt.repository;

import java.beans.Transient;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nt.entity.TouristEntity;

import jakarta.transaction.Transactional;

public interface TouristRepository extends JpaRepository<TouristEntity, Integer> {

	@Query("from TouristEntity where name=:name")
	public List<TouristEntity> getTouristByName(@Param ("name") String name);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM TouristEntity t WHERE t.budget >= :start AND t.budget <= :end")
	int removeTouristEntityByBudgetRange(@Param("start") double start,
	                                     @Param("end") double end);
}

