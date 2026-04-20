//static variable
package sem2advancejava;
class Student5{
	int id ;
	String name;
	static String college="KIET";
	
	Student5(int id , String name){
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("id="+id+"name="+name+ "  college="+college);
	}
}
public class stat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student5 s1= new Student5(1,"ram");
		s1.display();
		Student5 s2= new Student5(2,"Sita");
		s2.display();
		Student5.college="kiet deemed to be university";
		s2.display();
		System.out.println(Student5.college);
	}

}
