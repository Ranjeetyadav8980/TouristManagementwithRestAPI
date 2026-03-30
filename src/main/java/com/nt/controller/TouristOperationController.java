package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.nt.SpringBootRestProj08MineProjectApplication;
import com.nt.entity.TouristEntity;
import com.nt.service.ITouristServce;

@RestController
@RequestMapping("/")
public class TouristOperationController {

    private final SpringBootRestProj08MineProjectApplication springBootRestProj08MineProjectApplication;

    private static final int TouristEntity = 0;
	@Autowired   // ✅ Inject the service
    private ITouristServce itservice;

    TouristOperationController(SpringBootRestProj08MineProjectApplication springBootRestProj08MineProjectApplication) {
        this.springBootRestProj08MineProjectApplication = springBootRestProj08MineProjectApplication;
    }

	/*    @PostMapping("/save")
	public ResponseEntity<String> savedata(@RequestBody TouristEntity ent) {
	
	    try {
	        String msg = itservice.registerTourist(ent);
	        return new ResponseEntity<String>(msg, HttpStatus.CREATED);
	
	    } catch (Exception e) {
	        e.printStackTrace();  // ✅ to see real error in console
	        return new ResponseEntity<String>(
	                "problem in tourist enrollment",
	                HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	    
	    @GetMapping("/display") 
	    ResponseEntity<?>  displayTourist(){
	    	try {
	    		List<TouristEntity> list=itservice.fatchAlltourist();
	    		return new ResponseEntity<List<TouristEntity>>(list,HttpStatus.OK);
	    		
	    	}catch(Exception e ) {
	    		e.printStackTrace();
	    		 return new ResponseEntity<String>(
	                     "problem in tourist enrollment",
	                     HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
	    	
	    }
	    
	    @GetMapping("/find/{id}")
	    public ResponseEntity<?> dispayTouristById(@PathVariable ("id") Integer id){
	    	try {
	    		TouristEntity te=itservice.fetchTouristById(id);
	    		return new ResponseEntity<TouristEntity>(te,HttpStatus.OK);
	    	}catch(Exception e) {
	    		e.printStackTrace();
	    		 return new ResponseEntity<String>(
	                     "problem in tourist enrollment",
	                     HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
	    }
	    @PostMapping("/modify")
	    public ResponseEntity<String> modifyTourist(@RequestBody TouristEntity touris){
	    	try {
	    		String msg=itservice.updateTouristEntityDetails(touris);
	    		return new ResponseEntity<String>(msg,HttpStatus.OK);
	    	}catch(Exception e) {
	    		e.printStackTrace();
	    		 return new ResponseEntity<String>(
	                     "problem in tourist not updated",
	                     HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
	    	
	    }
	    */
	/*@GetMapping("findWithName/{name}")
	public ResponseEntity<?> findTouristsByName(@PathVariable("name") String name){
		try {
			List<TouristEntity> tourist=itservice.findAllbyName(name);
			return new ResponseEntity<List<TouristEntity>>(tourist,HttpStatus.OK);
			
		}catch(Exception e) {
			e.printStackTrace();
			
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}*/
        
	/*@PatchMapping("pupdate/{id}/{percentaeg}")
	    public ResponseEntity<?> modifyTouristBudgetDItailsByid(@PathVariable("id") int id,@PathVariable("percentaeg")double percentaeg){
	    	
	    	try {
	    		String resultMessage=itservice.updateTouristBudgetById(id, percentaeg);
	    		return new ResponseEntity<String>(resultMessage,HttpStatus.OK);
	    		
	    	}catch(Exception e) {
	    		e.printStackTrace();
	    		return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
	    }*/
	/*@DeleteMapping("delete/{tid}")
	public ResponseEntity< String> deleteById(@PathVariable("tid") int tid){
	try {
		String smg=itservice.removeTouristById(tid);
		return new ResponseEntity<String>(smg,HttpStatus.OK);
	}catch(Exception e) {
		e.printStackTrace();
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
	}*/
	
    @DeleteMapping("delete/{start}/{end}")
	public ResponseEntity<?> deleteTouristByBudgetRange(@PathVariable("start") double start,@PathVariable("end") double end){
		try {
		String msg=itservice.removeTouristEntityBYBudgetRange(start, end);
		return new ResponseEntity<String> (msg,HttpStatus.OK);
	}
		catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
    }
