/*Question 1: Student Names

You are given an array of student objects.
Each student has a name and marks.

const students = [
  { name: "Rahul", marks: 85 },
  { name: "Anita", marks: 92 },
  { name: "Karan", marks: 78 }
];

Task
Print only the names of all students.
*/

import java.util.Scanner;
public class Q1
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		Student students[] = new Student[3];
		for(int i=0;i<students.length;i++)
		{
			students[i] = new Student();
			System.out.println("Enter data for student : "+(i+1));
			System.out.println("Enter name.");
			students[i].setName(sc.nextLine());
			System.out.println("Enter marks.");
			students[i].setMarks(sc.nextInt());
			sc.nextLine();
		}

		for(int i=0;i<students.length;i++)
		{
			System.out.println("Name : "+students[i].getName());
		}

		sc.close();
		
	}
}

class Student
{
	private String name;
	private int marks;

	//getters and setters
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}

	public void setMarks(int marks)
	{
		this.marks = marks;
	}
	public int getMarks()
	{
		return marks;
	}
}