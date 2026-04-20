//Arbitrary object
package sem2advancejava;
@FunctionalInterface
interface MyInterface{
	void show(String msg);
}
interface int2{
	//0int cal(String s);
	String cal(String s);
}
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyInterface ref=String::toUpperCase;
		ref.show("java");
		//int2 i2=String::length;
		int2 i2=String::toUpperCase;
		System.out.println(i2.cal("java"));
	}

}
