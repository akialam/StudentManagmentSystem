package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;



public class Main2 {

	private static List<Student> studentList;
	public static void main(String[] args) {
		System.out.println("**********Student Management System************");
		System.out.println("*******Welcome********");
		studentList=new ArrayList<Student>();
		Student s1;
		s1=new Student("Aaquib alam", 19, "S-123");
		s1.enrollCourse("python");
		s1.enrollCourse("Java");
		s1.enrollCourse("D");
	//	s1.printStudentInfo();
		//System.out.println(s1);
		Student s2=new Student("Aesha",27, "S-12");
		s2.enrollCourse("Python");
		Student s3=new Student("Danish",28, "S-13");
		s3.enrollCourse("DSA");
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		
		
		
		System.out.println(s1.toString());
		
		Student result=findtStudentById("S-12");
		System.out.println(result);
		sortByname();
		

	}
	
	private static void sortByname() {
		Comparator<Student> studentNameComparator=new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		};
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findtStudentById(String studentId)
	{
		Student result=null;
		try {
		result=studentList.stream().filter(x->x.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No StudentId found"));
		}
		catch(RuntimeException e)
		{
			System.err.println("Student wit ID "+studentId+" not found");
		}
		return result;
		
	}

}
