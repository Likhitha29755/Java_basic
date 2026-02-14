package abc;
import java.util.List;
import java.util.ArrayList;

class Department{
	String name;
	Department(String name){
		this.name=name;
	}
}
class College{
	String name;
	List<Department> departments;
	College(String name, List<Department> departments){
		this.name=name;
		this.departments=departments;
	}
}
public class Aggregation {
	public static void main(String[] args) {
		Department d1 =new Department("CS");
		Department d2 =new Department("It");
		List<Department> list = new ArrayList<>();
		list.add(d1);
		list.add(d2);
		College c =new College("GSSS",list);
		for(Department d: c.departments) {
			System.out.println(c.name+" has "+d.name+" department ");
		}
	}
}
