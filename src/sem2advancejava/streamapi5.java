package sem2advancejava;

import java.util.*;

public class streamapi5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> l1 = List.of(34,56,23,56,89,12);
		
		List<Integer> l2 = l1.stream().sorted().toList(); // ascending order
		System.out.println(l2);
		
		List<Integer> l3 = l1.stream().sorted(Comparator.reverseOrder()).toList(); // descending order
		System.out.println(l3);
		
		List <Integer> l4 = l1.stream().sorted((x,y)->y.compareTo(x)).toList(); // descending order
		System.out.println(l4);
		
		List <Integer> l5 = l1.stream().sorted((x,y)->x.compareTo(y)).toList(); // ascending order
		System.out.println(l5);
	    
		int min =l1.stream().min((x,y)->x.compareTo(y)).get();
	    System.out.println(min);
	    
	    int max =l1.stream().max((x,y)->x.compareTo(y)).get();
	    System.out.println(max);
	}

}
