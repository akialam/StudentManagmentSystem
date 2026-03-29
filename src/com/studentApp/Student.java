package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	public Student(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId))
		{
			
		
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		courses=new ArrayList<String>();
		
		}
		
	}
	
	
	
	public void enrollCourse(String course)
	{
		if(validateCourseNAme(course))
		{
		if(!courses.contains(course))
		{
		courses.add(course);
		System.out.println("Student is enrolled to "+course+" successfully!");
		}
		}
	}
	public void printStudentInfo()
	{
		System.out.println("=============Student information=============");
		System.out.println("Student Name: "+name);
		System.out.println("Student Age: "+age);
		System.out.println("StudentId: "+studentId);
		System.out.println("Enrolled for : "+courses);
		
		
	}


	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}
	
	//Method Validation
	
	public boolean validateAge(int age)
	{
		if (age>=19 && age<=35)
		{
			return true;
		}
				
		else
		{
			System.err.println("Invalid Age!!! Student Age needs to be between 19 and 35");
			return false;
		}
				
		
	}
	
	
	
	public boolean validateStudentId(String studentId)
	
	{
		String studentIdRegx="S-\\d+$";
		Pattern studentIdPattern=Pattern.compile(studentIdRegx);
		Matcher studentIdMatcher=studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches())
		{
			return true;
		}
		else
		{
			System.err.println("Student Id does not match");
			return false;
		}
		
	}
	public boolean validateName(String name)
	{
		//Aaquib aaquib AAQUIB a-z-small and caps 
		//^ start of string with alphabate ,$ end with albhbate
		String nameRegex="^[a-zA-Z\\s]+$";
		
		Pattern namePattern=Pattern.compile(nameRegex);
		Matcher nameMatcher=namePattern.matcher(name);
		if(nameMatcher.matches())
		{
			return true;
		}
		else
		{
			System.err.println("Invalide name !!! Please check the name");
			return false;
		}
				
	}
	
	public boolean validateCourseNAme(String course)
	{
		if(course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Python"))
		{
		return true;
		}
		else
		{
			System.err.println("Invalide course name "+course);
			return false;
		}
		
	}



	public String getName() {
		return name;
	}



	public int getAge() {
		return age;
	}



	public String getStudentId() {
		return studentId;
	}



	public List<String> getCourses() {
		return courses;
	}
	
	
}
