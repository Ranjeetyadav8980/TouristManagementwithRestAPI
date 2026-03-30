package com.nt.service;

import java.util.List;

import com.nt.entity.TouristEntity;

import jakarta.persistence.EntityNotFoundException;

public interface ITouristServce {

	public String registerTourist(TouristEntity entity);
	public List<TouristEntity> fatchAlltourist();
	public TouristEntity fetchTouristById(Integer tid) throws EntityNotFoundException;
	public String updateTouristEntityDetails(TouristEntity te)throws EntityNotFoundException;
	public List<TouristEntity> findAllbyName(String name);
	public String updateTouristBudgetById(int tid,double hikeprecentege) throws EntityNotFoundException;
	public String removeTouristById(int tid)throws EntityNotFoundException;
	public String removeTouristEntityBYBudgetRange(double Start ,double end);
}
