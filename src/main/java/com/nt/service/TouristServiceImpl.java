package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.TouristEntity;
import com.nt.repository.TouristRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TouristServiceImpl implements ITouristServce {
	@Autowired
	private TouristRepository trpo;
	@Override
	public String registerTourist(TouristEntity entity) {
	Integer it=trpo.save(entity).getTid();
		return it+"    Tourist data save is the successfully    ";
	}
	@Override
	public List<TouristEntity> fatchAlltourist() {
		List<TouristEntity> list=trpo.findAll();
	
		list.sort((t1,t2)-> t1.getTid().compareTo(t2.getTid()));
		return list;
	}

	@Override
	public TouristEntity fetchTouristById(Integer tid) throws EntityNotFoundException {
		// TODO Auto-generated method stub
		return trpo.findById(tid).orElseThrow(()->new EntityNotFoundException(tid+"Tourist not found exception "));
	}
	@Override
	public String updateTouristEntityDetails(TouristEntity te) throws EntityNotFoundException {
		Optional<TouristEntity> tourist=trpo.findById(te.getTid());
		if(tourist.isPresent()) {
			 trpo.save(te);
			return te.getTid()+" upadate data successfully  ";
		}
		else {
			throw new EntityNotFoundException(te.getTid()+"not found");
		}
	}
	@Override
	public List<TouristEntity> findAllbyName(String name) {
		// TODO Auto-generated method stub
		return trpo.getTouristByName(name);
	}

@Override
	public String updateTouristBudgetById(int tid, double hikeprecentege) throws EntityNotFoundException {
		Optional<TouristEntity> opt=trpo.findById(tid);
		if(opt.isPresent()) {
			TouristEntity to=opt.get();
			double budget=to.getBudget();
			double newBudget=budget+(budget*hikeprecentege/100.0);
			
			to.setBudget(newBudget);
			trpo.save(to);
			return "tourist budget is hiked .... and the new budget is "+newBudget;
		}
		else {
			throw new EntityNotFoundException(tid +"tid tourist is not found for updated  ");
		}
	}

@Override
public String removeTouristById(int tid) throws EntityNotFoundException {
	Optional<TouristEntity> opt=trpo.findById(tid);
	if(opt.isPresent()) {
		trpo.deleteById(tid);
		return tid+"  id is the deleted successfully";
	}
	throw new EntityNotFoundException("id is not found for deletion");
}
@Override
public String removeTouristEntityBYBudgetRange(double Start, double end) {
		int count=trpo.removeTouristEntityByBudgetRange(Start, end);
		
	return count == 0?" tourist not found for deletion ":count +"  no:of toruist are found and delete";
}
}
