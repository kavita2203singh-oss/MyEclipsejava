package sem2advancejava;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Collage{
	String name;
	int id;
	Collage(int id, String name){
		this.id=id;
		this.name=name;
	}
}

class Employee{
	String name;
	int id;
	int salary;
	Employee(int id, String name, int salary){
		this.id=id;
		this.salary=salary;
		this.name=name;
	}
}
class Number{
	int numbers;
	Number(int numbers){
		this.numbers=numbers;
	}
}
public class streamapi2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Collage> stud = Arrays.asList(
				new Collage(1,"xyz"),
				new Collage(2,"alice"),
				new Collage(3,"zoya")
				);
		List<String> names=stud.stream().map(s->s.name).collect(Collectors.toList());
		System.out.println(names);
		
		List<Employee> emp = Arrays.asList(
				new Employee(120,"xyz",000),
				new Employee(1,"abc",70000),
				new Employee(1,"ram",49000),
				new Employee(1,"riya",66000),
				new Employee(1,"sonal",60000)
				);
		List<String> namess = emp.stream().filter(x->x.salary<60000).map(s->s.name.toUpperCase()).collect(Collectors.toList());
		System.out.println(namess);
		
		
		List<Number> num = Arrays.asList(
		new Number(4),
		new Number(8),
		new Number(15),
		new Number(22)
		);
		
		List<Integer> l5=num.stream().filter(x->x.numbers>20).map(s->s.numbers*3).collect(Collectors.toList());
		System.out.println(l5);
	}

}
