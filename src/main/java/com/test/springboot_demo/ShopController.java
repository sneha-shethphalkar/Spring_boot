package com.test.springboot_demo;

import java.util.List;
import java.util.ArrayList;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class ShopController {

    @Autowired
    private ShopServices services;

   
       // get student name 
    @GetMapping("/Studentname")
    public String getStudentName() {
        return services.getName();
      }
    
    
     //get all students name
     List<Student> ls = new ArrayList<Student>();
    @GetMapping("/allstudent")
    public List<Student> allStudent() {
        return ls;
    }

    
       //add the student     
    @PostMapping(
    	    value = "/addstudent",
    	    consumes = "application/json",
    	    produces = "application/json"
    	)
    	public Student addStudent(@RequestBody Student obj) {
    	   ls.add(obj);
    	   System.out.println(obj.getName());
    	    return obj;
    	}
    
    
     //get  student by age
    @GetMapping("/studentbyage/{age}")
    public Student getStudentByAge(@PathVariable int age) {
        System.out.println("Age is: " + age);
        for (Student student : ls) {
            if (student.getAge() == age) {
                return student; 
            }
        }
        return null;  
     }
    
    
    // Update age by student name and return updated object
    @PutMapping(
        value = "/updateagebyname/{name}",
        consumes = "application/json",
        produces = "application/json"
    )
    public Student updateAgeByName(
            @PathVariable String name,
            @RequestBody Student updatedStudent) {
        for (Student student : ls) {
            if (student.getName().equalsIgnoreCase(name)) {
                student.setAge(updatedStudent.getAge());
                return student; 
            }
        }
        throw new RuntimeException("Student not found"); 
    }
    

      //delete  student from  name
    @DeleteMapping("/deletebyname/{name}")
    public List<Student> deleteStudentByName(@PathVariable String name) {
        Student result = null;
        for (Student student : ls) {
            if (student.getName().trim().equalsIgnoreCase(name)) {
                result = student;
                break;
            }
        }
        if (result != null) {
            ls.remove(result);//single element remove karat
            return ls;   
        }
        throw new RuntimeException("Student " +name+" not found" );
    }


    //delete all the student 
    @DeleteMapping("/deleteall")
    public List<Student> deleteAllStudents() {
        ls.clear();   //list clear karat
        return ls;   
    }
    
    
}//ShopController

       
    

