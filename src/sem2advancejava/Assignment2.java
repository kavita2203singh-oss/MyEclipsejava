package sem2advancejava;

import java.util.*;


public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> attendance = Arrays.asList(75,66, 45, 82, 60,12, 90, 55);
		List<Integer> pass = attendance.stream().filter(a -> a > 60).toList();
		List<Integer> fail = attendance.stream().filter(a -> a <= 60).toList();
		System.out.println("Pass: " + pass);
		System.out.println("Fail: " + fail);
		
		
		List<Integer> list = Arrays.asList(10, 60, 45, 80, 30);
		long count = list.stream().filter(n -> n > 50).count();
		System.out.println("Count: " + count);
		
		list.stream().filter(n -> n % 2 == 0).map(n -> n * n).forEach(System.out::println);
		
		int l2 = list.stream().filter(x->x%2!=0).map(x->2*x).reduce(0, Integer::sum);
        System.out.println("Sum: " + l2);
        
        List<String> Student = List.of("Aarav","Aditi","Barkha","Priyanshi","Sujal","Nipun","Aria","Ayaan");
        Student.stream().filter(s -> s.startsWith("A")).sorted().limit(3).forEach(System.out::println);
        
        list.stream().distinct().sorted(Comparator.reverseOrder()).forEach(System.out::println); 
        
        List<Integer> result = list.stream().distinct().filter(n -> n % 2 == 0).map(n -> n * n).sorted().toList();
        System.out.println("Result: " + result);
        int min = result.stream().min(Integer::compare).get();
        int max = result.stream().max(Integer::compare).get();
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
	}

}
