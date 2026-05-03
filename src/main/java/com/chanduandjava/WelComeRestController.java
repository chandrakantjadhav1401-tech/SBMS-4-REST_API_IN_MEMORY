package com.chanduandjava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class WelComeRestController {

	//provider-Eclipes APIs /Server
	//Consumer -Browser ,Postman //Client
	//localhost:8080/welcome
	
	
//	@GetMapping("/welcome")//end point  
//	public String welcome()
//	{
//		String msg="Welcome we are larening RESI API";
//		
//		return msg; 
//	}
	
	@GetMapping("/welcome")//end point  
	public ResponseEntity<String> welcome()
	{
		String msg="Welcome we are larening RESI API";
		
		return new ResponseEntity<String>(msg,HttpStatus.OK); 
	}
	
//	@GetMapping("/GetNames")//end point 
//	public Map<Integer, String> GetNames()
//	{
//		Map<Integer, String>map=new HashMap<Integer, String>();
//		map.put(1, "ram");
//		map.put(2, "shyam");
//		map.put(3, "onkar");
//		
//		
//		return map;
//	}
	
	@GetMapping("/GetNames")//end point 
	public ResponseEntity<Map<Integer, String>> GetNames()
	{
		Map<Integer, String>map=new HashMap<Integer, String>();
		map.put(1, "ram");
		map.put(2, "shyam");
		map.put(3, "onkar");
		
		
		return new ResponseEntity<Map<Integer, String>>(map,HttpStatus.CREATED); 
	}
	
	
	
//	@GetMapping("/Student/{id}")
//	public ResponseEntity<Student> getStudent(@PathVariable int id)
//	{
//	what is the @PathVariable 
//	URL like this => http://localhost:8080/Student/1
//		System.err.println(id);
//		Student s1=new Student(1, "Ram", "Dharashiv");
//		Student s2=new Student(2, "shyam", "sambhajinagar");
//		Student s3=new Student(3, "onkar", "tuljapur");
//		
//		List<Student> asList = Arrays.asList(s1,s2,s3);
////		return asList;
//		
//		
//		for(Student st:asList)
//		{
//			if(st.getId()==id)
//			{
//				return new ResponseEntity<Student>(st,HttpStatus.OK);
//			}
//		}
//		
//		throw new RuntimeException("Student Not Found with id ");
//		
//		
// 		
//	}
	
	
	@GetMapping("/Student/")
	public ResponseEntity<Student> getStudent(@RequestParam int id)
	{
//		what is requestParam 
//		like that this type URL=> http://locahost:8080/Student/?id=1 
		
		System.err.println(id);
		Student s1=new Student(1, "Ram", "Dharashiv");
		Student s2=new Student(2, "shyam", "sambhajinagar");
		Student s3=new Student(3, "onkar", "tuljapur");
		
		List<Student> asList = Arrays.asList(s1,s2,s3);
//		return asList;
		
		
		for(Student st:asList)
		{
			if(st.getId()==id)
			{
				return new ResponseEntity<Student>(st,HttpStatus.OK);
			}
		}
		
		throw new RuntimeException("Student Not Found with id ");
		
		
 		
	}
	
//	Return All
	@GetMapping("/getall")
	public ResponseEntity<List<Student>> GetAllStudent()
	{
		List<Student> list=new ArrayList<Student>();
		list.add(new Student(103, "tukaram", "pokhari"));
		list.add(new Student(104, "sai", "vaijapr"));
		list.add(new Student(105, "shyam", "jalgoan"));
		
		
		return new ResponseEntity<List<Student>>(list,HttpStatus.OK);
	}
	
	
	
	
	
	@PostMapping("/save")
	public ResponseEntity<String> saveStudent(@RequestBody Student student)
	{
		System.err.println(student);
		
		
		return new ResponseEntity<String>("student register successfully ",HttpStatus.OK);
	}
	
	
	@PostMapping("/saveall")
	public ResponseEntity<String> saveStudentAll(@RequestBody List<Student> student)
	{
		for(Student student2:student)
		{
			System.err.println(student2);
		}
		
		
		return new ResponseEntity<String>("student register successfully ",HttpStatus.OK);
	}
	
//	variable name and json data filed also some 
	
	
	
	
}
