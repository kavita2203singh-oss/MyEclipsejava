package sem2advancejava;
import java.util.*;
public class foreachmethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> l2=new ArrayList<>();
		l2.add("alex");
		l2.add("riya");
		l2.add("shivam");
		l2.forEach(i->System.out.println(i+"!"));
		l2.forEach(i->System.out.println(i.toUpperCase()));
		l2.forEach(i->System.out.println("hello" + i));
		l2.forEach(i->System.out.println(i.startsWith("a")));
		l2.forEach(i->{
			if(i.length()>5) {
				System.out.println(i);
			}
		});
		l2.forEach(System.out::println);
	}

}
