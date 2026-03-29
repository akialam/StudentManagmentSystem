package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;



public class Main {

	private static List<Student> studentList;
	private static Scanner sc;
	
	public static void main(String[] args) {
		System.out.println("**********Student Management System************");
		System.out.println("*******Welcome********");
		studentList=new ArrayList<Student>();
		
		sc= new Scanner(System.in);
		while(true)
		{
		System.out.println("Select an Oprion----");
		System.out.println("1. Register a Student");
		System.out.println("2. Find Student with StudentId");
		System.out.println("3. List All Student information");
		System.out.println("4. List All Student information in sorted order");
		System.out.println("5. Exit()");
		
		
		int option=sc.nextInt();
		
		switch (option) {
		case 1: enrollStudent(sc);
			
			break;
		case 2: findtStudentById(sc);
			break;
		case 3: printAllStudentData();
			break;
		case 4: sortByname();
			break;
		case 5: exit();
			break;
			
		default: System.out.println("Invalide option selected.. select between 1 to 5");
			break;
		}
		}
		//Read input from the terminal
		
		
		
		

	}
	
	private static void exit() {
		System.out.println("Good By...");
		System.exit(0);
		
	}

	private static void printAllStudentData() {
		if(studentList.size()>0)
		{
		System.out.println("*******************Print All student Information*******************");
		for (Student student : studentList) {
			student.printStudentInfo();
		}
		System.out.println("------------------********************-------------------------------");
		}
		else
		{
			System.err.println("Student List is Empty!!!..No Student Record found");
		}
	}

	private static void findtStudentById(Scanner sc2) {
		
		Student studentFound=null;
		System.out.println("Enter Student ID");
		String studentId=sc2.next();
		try {
			studentFound=studentList.stream().filter(x->x.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No StudentId found"));
		}
		catch(RuntimeException e)
		{
			System.err.println("Student wit ID "+studentId+" not found");
		}
		studentFound.printStudentInfo();
		
	}

	private static void enrollStudent(Scanner sc2) {
		System.out.println("Enter Student Name: ");
		String name=sc2.next();
		//System.out.println("You have entered the name "+name);
		
		System.out.println("Enter Student Age: ");
		int age=sc2.nextInt();
		//System.out.println("You have entered the Age "+age);
		
		System.out.println("Enter Student Id: ");
		String studentId=sc2.next();
		//System.out.println("You have entered the Student Id "+studentId);
		
		Student newStudent=new Student(name, age, studentId);
		studentList.add(newStudent);
		
		while(true)
		{
		System.out.println("Enter the course to be enrolled!!... Type done to Exit");
		
		String courseName=sc2.next();
		if(courseName.equalsIgnoreCase("Done"))
		{
			break;
		}
		
		newStudent.enrollCourse(courseName);
		
		}
		
		newStudent.printStudentInfo();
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
		//System.out.println(studentList);
		printAllStudentData();
		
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
