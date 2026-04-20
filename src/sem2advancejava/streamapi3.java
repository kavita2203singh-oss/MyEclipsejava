package sem2advancejava;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class streamapi3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1=List.of(10,30,45,56,10,6,34,30);
		// distinct() method
		l1.stream().distinct().forEach(System.out::println);
		// skip() method
		List<Integer> l2=l1.stream().distinct().skip(3).toList();
		System.out.println(l2);
		// limit() method
		List<Integer> l3=l1.stream().skip(1).limit(4).toList();
		System.out.println(l3);
		// count() method
		long c=l1.stream().count();
		System.out.println(c);
		long c2 = l1.stream().skip(1).limit(4).count();
		System.out.println(c2);
		
		List<Integer> l4=l1.stream().filter(x->x%2==0).limit(4).toList();
		System.out.println(l4);
		
		//toArray
		Object ar[] = l1.stream().toArray();
		System.out.println(Arrays.toString(ar));
		
		
		
	}

}
