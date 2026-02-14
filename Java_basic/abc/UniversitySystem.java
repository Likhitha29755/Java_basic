/*Problem 1: University Management System

Create a base class Person with fields name and age, initialized via constructor.

Derive classes student and Professor.

Student has rollNumber and course, while Professor has employeeId and subject.

Add a method displayDetails() in Person and override it in both derived classes.

Demonstrate polymorphism by storing both student and Professor objects in a Person [] array and calling displayDetails().
*/

package abc;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
	void displayDetails() {
		System.out.println(name+" "+age);
	}
}
class Student extends person{
	int rollnumber;
	String course;
	Student(String name,int age,int rollnumber,String course){
		super(name,age);
		this.rollnumber=rollnumber;
		this.course=course;
	}
	void displayDetails() {
		System.out.println(name+" "+age+" "+rollnumber+" "+course);
	}
}
class Professor extends person{
	int employeeId;
	String subject;
	Professor(String name,int age,int employeeId,String subject){
		super(name,age);
		this.employeeId=employeeId;
		this.subject=subject;
	}
	void displayDetails() {
		System.out.println(name+" "+age+" "+employeeId+" "+subject);
	}
}
public class UniversitySystem {
	public static void main(String[] args) {
		person[] people= {
				new Student("Likhitha",20,101,"cs"),
				new Professor("Dhanu",25,201,"physics")
		};
		for(person p:people)
			p.displayDetails();
		
	}
}
