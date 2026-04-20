package sem2advancejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class streamapi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1. Method
		int arr[] = {1,2,3,8,5,9,4,6,7};
		IntStream s=Arrays.stream(arr);
		s.forEach(x->System.out.println(x));
		
		//2. Method values
		Stream<Integer> s2=Stream.of(2,4,5,6,7,8);
		s2.forEach(x->System.out.println(x));
		
		//3. Method collection
		List<Integer> l3 = new ArrayList<>();
		l3.add(45);
		l3.add(89);
		l3.add(23);
		l3.add(70);
		Stream<Integer> s3=l3.stream();
		s3.forEach(x->System.out.println(x));
		
		
	}

}
