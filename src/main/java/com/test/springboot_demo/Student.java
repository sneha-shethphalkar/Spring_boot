package com.test.springboot_demo;

public class Student {
  int age;
  String name;
  
  public Student(int age,String name) {
	   this.age=age;
	   this.name=name;
  }
  
  public Student() {
	  super();
  }
  
  void setname(String name) {
	  this.name = name;
  }
  
  void setAge(int age) {
	  this.age = age;
  }
  
 public int getAge() {
	  return age;
  }
  
  public String getName() {
	  return name;
  }
}
