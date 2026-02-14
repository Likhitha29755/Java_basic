package abc;
class Teacher{
	String name;
	Teacher(String name){
		this.name=name;
	}
}
class subject{
	String title;
	subject(String title){
		this.title=title;
}
public class Association {
	public static void main(String[] agrs) {
		Teacher t = new Teacher("HC Verma");
		subject s =new subject("Mathematics");
		System.out.println("Teacher: "+t.name);
		System.out.println("Subject: "+s.title);
	}
}
}
