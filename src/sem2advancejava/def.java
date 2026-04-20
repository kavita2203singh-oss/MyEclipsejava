package sem2advancejava;
interface inter1{
	//void show();
	default void def1() {
		System.out.println("default method inside interface1");
	}
}
interface inter2{
	//void show();
		default void def1() {
			System.out.println("default method inside interface2");
		}
}

public class def implements inter1,inter2{
	public void def1() {
		inter1.super.def1();
		inter2.super.def1();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		def d=new def();
		d.def1();
		
	}

}
