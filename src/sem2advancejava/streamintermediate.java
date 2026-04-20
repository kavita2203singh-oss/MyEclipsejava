package sem2advancejava;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamintermediate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = new ArrayList<>();
		List<Integer> l3 = new ArrayList<>();
		l3.add(45);
		l3.add(89);
		l3.add(20);
		l3.add(70);
		//Stream<Integer> s3=l3.stream();
		 Stream<Integer> s3=l3.stream();
		 s3.filter(x->x%2==0).forEach(x->System.out.println(x));
		
		List<Integer> l4=l3.stream().filter(x->x%2==0).collect(Collectors.toList());
		
		List<Integer> l5=l3.stream().filter(x->x%2==0).map(x->x*x).collect(Collectors.toList());
		
		System.out.println(l4);
		
		System.out.println(l5);
		
		
		//s3.forEach(x->{
			//if(x%2==0)
				//list.add(x);
		//});
		//System.out.println(list);

	}

}
