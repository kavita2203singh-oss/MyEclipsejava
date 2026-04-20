package sem2advancejava;
import java.util.*;
import java.util.stream.Collectors;
public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> Student = List.of("Aarav","Barkha","Priyanshi","Sujal","Nipun","Ria");
		List<String> names = Student.stream().map(s -> s).collect(Collectors.toList());
		System.out.println(names);
		List<Integer> l1 = List.of(20,40,60,80,95,15);
		List<Integer> l2 = l1.stream().filter(x->x>50).collect(Collectors.toList());
		System.out.println(l2);
		List<Integer> l3 = l1.stream().filter(y->y>20).collect(Collectors.toList());
		System.out.println(l3);
		List <String> l4 = Student.stream().filter(a->a.startsWith("A")).toList();
		System.out.println(l4);
		List <String> l5 = Student.stream().filter(a1->a1.endsWith("a")).toList();
		System.out.println(l5);
		List <Integer> l6 = l1.stream().filter(s1->s1>0).collect(Collectors.toList());
		System.out.println(l6);
		List <Integer> l7 = l1.stream().filter(s->s%2!=0).collect(Collectors.toList());
		System.out.println(l7);
		List <String> l8 = Student.stream().filter(s2->s2.contains("a")).toList();
		System.out.println(l8);
		List<String> l9 = Student.stream().filter(s3->s3.length()>5).toList();
		System.out.println(l9);
		List<Integer> ll = l1.stream().filter(r->r%3==0).collect(Collectors.toList());
		System.out.println(ll);
		List<String> l = Student.stream().map(s -> s.toUpperCase()).toList();
		System.out.println(l);
		List<Integer> t = l1.stream().map(e->e+10).collect(Collectors.toList());
		System.out.println(t);
		List<Integer> y = Student.stream().map(d->d.length()).toList();
		System.out.println(y);
		List<Character> q = Student.stream().map(f->f.charAt(0)).toList();
		System.out.println(q);
		List<Integer> h = l1.stream().map(k -> k < 0 ? 0 : k).toList();
		System.out.println(h);
		List<Integer> i = l1.stream().map(g->g*g).toList();
		System.out.println(i);
		List<Integer> z = l1.stream().map(u->u*2).toList();
		System.out.println(z);
		List<Integer> j = l1.stream().filter(b->b>20).map(b->b*3).toList();
		System.out.println(j);
		List<String> n3 = Student.stream().filter(v->v.length() > 4).map(v->v.toUpperCase()).toList();
		System.out.println(n3);
		List<Employee> emp = Arrays.asList(
				new Employee(120,"xyz",000),
				new Employee(1,"abc",70000),
				new Employee(1,"ram",49000),
				new Employee(1,"riya",66000),
				new Employee(1,"sonal",60000)
				);
		List<String> namess = emp.stream().filter(x->x.salary>760000).map(s->s.name.toUpperCase()).collect(Collectors.toList());
		System.out.println(namess);
		
	
	}

}
