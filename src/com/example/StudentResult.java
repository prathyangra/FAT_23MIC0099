package com.example;

public class StudentResult {
	public static void main(String args[]) {
		String name="Prathyangra R";
		String regNo="23MIC0099";
		String course=" Integrated M.tech";
		String subject="Application Development & Deployment Architecture";
		int marks=89;
		String grade="A";
		System.out.println("Student Name: "+name);
		System.out.println("Register Number: "+regNo);
		System.out.println("Course: "+course);
		System.out.println("Subject: "+subject);
		System.out.println("Marks: "+marks);
		System.out.println("Grade: "+grade);
		System.out.println("Message: Result Build Successful");
		
		int totalMarks=500;
		String status;
		if(marks>=50) {
			status="Pass";
		}else {
			status="Fail";
		}
		System.out.println("Total Marks: "+totalMarks);
		System.out.println("Result Status: "+status);
	}
}
