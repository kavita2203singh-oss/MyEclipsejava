package sem2advancejava;
class Student4{
	int id;
	String name;
	// no argument constructor
	Student4(){
		System.out.println("no-agr constructor");
		id=2;
	}
	// parameterize constructor
	Student4(int id, String name){
		this.id=id;
		this.name=name;
		System.out.println(id+" "+name);
	}
	//copy constructor
	Student4(Student4 e){
		this.id=e.id;
		this.name=e.name;
		System.out.println("Copy value="+id+ " "+name);
	}
}
public class construct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student4 s1=new Student4();// no argument constructor
		System.out.println(s1.id);
		Student4 s2=new Student4(101,"XYZ");// parameterize constructor
		Student4 s3=new Student4(s2);//copy constructor
		System.out.println(s3.id + " " + s3.name);
	}

}
