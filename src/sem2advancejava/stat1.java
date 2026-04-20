//abstract keyword
package sem2advancejava;

abstract class shape{
	abstract public void calculate(int x, int y);
	public void show() {
		
	}
	
}
class Rectangle extends shape{
	public void calculate(int l, int b) {
		int area=l*b;
		System.out.println("area="+area);
	}
}
public class stat1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shape s=new Rectangle();
		s.calculate(3, 8);
	}

}
