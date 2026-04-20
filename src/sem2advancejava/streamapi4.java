package sem2advancejava;

import java.util.List;
import java.util.Optional;

public class streamapi4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1=List.of(11,34,56,34,78,55);
		l1.stream().reduce((e1,e2)->e1+e2).ifPresent(System.out::println);
		Optional x=l1.stream().reduce((e1,e2)->e1+e2);
		System.out.println(x);
		
		//2nd way
		int sum = l1.stream().reduce(0,(e1,e2)->e1+e2);
		System.out.println(sum);
		int product = l1.stream().reduce(1,(e1,e2)->e1*e2);
		System.out.println(product);
		//max
		Optional t = l1.stream().reduce((e1,e2)->e1>e2?e1:e2);
		System.out.println(t);
		//count
		int count = l1.stream().reduce(0,(e1,e2)->e1+1, Integer::sum);
		System.out.println(count);
		
		int num = l1.stream().filter(e->e%2==0).reduce(0,(e1,e2)->e1+e2);
		System.out.println(num);
		List<String> l2=List.of("ab","cd","ef","ghij","klmno");
		String s= l2.stream().filter(a->a.length()>3).reduce("",(e1,e2)->e1+e2);
		System.out.println(s);
		 int odd=l1.stream().filter(b->b%2!=0).reduce(1,(e1,e2)->e1*e2);
		 System.out.println(odd);
		 String r = l2.stream().reduce(" ",(e1,e2)->e1+e2);
		 System.out.println(r);
		 String u = l2.stream().reduce(" ",(e1, e2) -> e1.length() > e2.length() ? e1 : e2);
		 System.out.println(u);
		 
		 List<Integer> l3=List.of(11,34,56,34,78,55,-1,-5);
		 int y = l3.stream().map(a->a<0?0:a).reduce(0,Integer::sum);
		 System.out.println(y);
		
	}

}
