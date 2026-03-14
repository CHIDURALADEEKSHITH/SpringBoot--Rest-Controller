package com.klef.springboot.restcontroller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 
@RestController
public class ClientController {

	List<Employee> emplist = new ArrayList<Employee>();
	
	@RequestMapping(path = "/",method = RequestMethod.GET)
	public String  demo() {
		
		return "Hi spring Boot..";
	}
	
	@GetMapping(path="/demo1")
   public String demo1() {
	
	return "Spring Boot Backend technology";
   }
	
	@GetMapping("demo2")
	public String demo2() {
		
		return "React - Front end Technology";
	}
	
	@GetMapping("demo3")
	public String demo3(@RequestParam("id")  int eid) {
		
		return "employee ID="+eid; 
	}
	
	@GetMapping("demo4")
	public String demo4(@RequestParam("name") String ename) {
		
		return "Emp name="+ename;
	}
	
	@GetMapping("demo5")
	public String demo5(@RequestParam int id) {           //no need to give param name id will be taken as param name
	
		return "Emp ID="+id;
	}
	
	@GetMapping("add")
		public String demo6(@RequestParam  int a,@RequestParam  int b) {
		
			return "Output="+(a+b); 
		}
	
	@GetMapping("combine")
	   public String demo7( @RequestParam String fname,@RequestParam String lname) {
		
		return fname+"-"+lname;  
	}
    
	@GetMapping("test1/{eid}")
	public String demo8(@PathVariable("eid") int id) {
		
		return "Employe ID="+id;
	}
	
	@GetMapping("test2/{name}")
	public String demo9(@PathVariable  String name) {
		
		return "Employe name="+name; 
	}
	
	@GetMapping("test3/{a}/{b}")
	public String demo10(@PathVariable int a,@PathVariable  int b) {
		
		return "Results="+(a-b);
	}

	@GetMapping("test4/{fname}/{lname}")
	public String demo11(@PathVariable String fname, @PathVariable String lname) {
		 
		return fname+"-"+lname;
	}
	
	@GetMapping("check")
	public String check(@RequestParam int x,@RequestParam int y) {
		String msg=null;
		
		msg=(x>y) ?  "x is big": "y is big"; 	
		return msg;
	}
	
	 @PostMapping("addemp")
	public String addEmployee(@RequestBody  Employee emp) {  
		emplist.add(emp);
		return "Employee added successfully";
	}
	
	 @GetMapping("viewemps")
	public List<Employee> displayEmployee() {
		 
		return emplist;
		
	}
}
