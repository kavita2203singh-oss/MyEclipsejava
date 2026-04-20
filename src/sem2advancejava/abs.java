//interface
package sem2advancejava;

interface i11{
	public void calculate(int x);
}
class square implements i11{
	public void calculate(int p) {
		int area = p*p;
		System.out.println(area);
	}
}
public class abs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		i11 s = new square();
		s.calculate(8);
	}

}
