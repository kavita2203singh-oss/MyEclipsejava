package sem2advancejava;
class Test3{
	Test3(){
		var x=23;
		System.out.println(x);
	}
	void check() {
		var s="hello";
		System.out.println(s);
		// String check(){
		// var s="hello"
		// return s;
	}
}
public class localvariableintference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test3 t3 = new Test3();
		t3.check();
		for(var i=0;i<=4;i++) {
			System.out.println(i);
		}
		
	}

}
