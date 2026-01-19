package com.test.springboot_demo;

import org.springframework.stereotype.Service;

@Service
public class ShopServices {
   public Student getStudent() {
	   return new Student(1,"sneha");
   }
   
   public String getName() {
	   return "sneha";   }
   
   
}
