package sem2advancejava;
import java.util.*;
@FunctionalInterface
interface TwoIntPredict{
	int getGreater(int a, int b);
}
interface range{
	boolean isBetween(int c, int d, int e);
}
public class comp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TwoIntPredict maxFinder = (a,b)->(a>b)?a:b;
		int num1= 10, num2 = 6;
		int Number = maxFinder.getGreater(num1, num2);
		System.out.println(num1 + " and " + num2);
		System.out.println("Greater number: " + Number);
		
		List<String> l1 = Arrays.asList("a","b","c","d");
		System.out.println("list in upper case: ");
		l1.forEach(l->System.out.println(l.toUpperCase()));
		
		range check =(num,start,end)->(num >= start && num <= end);
		boolean result = check .isBetween(25, 10, 50);
		System.out.println(result);
		
		List<Integer> number = new ArrayList<>();
		number.add(6);
		number.add(7);
		number.add(24);
		number.add(10);
		number.add(9);
		Collections.sort(number, Collections.reverseOrder());
		System.out.println(number);
		
	}

}
