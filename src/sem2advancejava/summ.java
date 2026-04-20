package sem2advancejava;
interface Mathutil{
	void show();
}
class inter5{
	static int add(int x, int y) {
		return x+y;
	}
	static void even(int a) {
		if(a %2==0) {
			System.out.println("even");
		}else {
			System.out.println("odd");
		}
	}
	static void max(int c, int d) {
		if(c>d) {
			System.out.println("max = " + c);
		}else {
			System.out.println("max = " + d);
		}
	}
}
public class summ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result = inter5.add(10, 20);
        System.out.println("Sum = " + result);

        inter5.even(7);
        inter5.max(10, 7);
	}

}
