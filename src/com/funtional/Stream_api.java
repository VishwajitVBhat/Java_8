package com.funtional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;




class Employee{
	private int id;
	private String name;
	private String desc;
	int sal;
	
	public Employee(int id, String name, String desc, int sal) {
		super();
		this.id = id;
		this.name = name;
		this.desc = desc;
		this.sal=sal;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", desc=" + desc + ",Salary="+ sal +"]";
	}
		
}
public class Stream_api {
 public static void main(String[] args) {
//	List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9,15,24,34,45,56,25);
//	Stream<Integer> stream=list.stream();
//	stream.filter(i->(i%2==0)).forEach(System.out::println);
//	
//	List<Integer> oddnums=list.stream().filter(i->(i%2!=0)).toList();
//	System.out.println(oddnums);
	
	
	List<Employee> emp=Arrays.asList(new Employee(1,"abishek","test",2346),new Employee(2,"ankit","development",8274),new Employee(3,"sumath","webtec",8756),new Employee(4,"darshan","development",623547), new Employee(5,"chinna","development",38476));
//	List<Employee> emp1=Arrays.asList(new Employee(1,"vinod","test"),new Employee(2,"anvit","development"),new Employee(3,"sumath","webtec"),new Employee(4,"darshan","development"), new Employee(5,"chinna","development"));

//	emp.stream().filter(i->i.name.startsWith("a")).forEach(System.out::println);
//	emp.stream().filter(i->i.desc.equals("development")).forEach(System.out::println);
//	emp.stream().filter(i->i.name.startsWith("a")).map(n->n.name.toUpperCase()).forEach(System.out::println);
//	list.stream().map(n->n*n).forEach(System.out::println);
	
//	emp.stream().sorted(Comparator.comparing(Employee::getName).reversed()).forEach((x)->System.out.println(x.getName()));
//	List<List<Employee>> emplist=Arrays.asList(emp,emp1);
//	System.out.println(emplist);
//	List<Employee> flatedemplist=emplist.stream().flatMap(List::stream).toList();
//	System.out.println(flatedemplist.get(1).getName());
	Employee max=emp.stream().max(Comparator.comparing(Employee::getSal)).orElseThrow();
	System.out.println(max);
	emp.stream().sorted(Comparator.comparing(Employee::getSal).reversed()).skip(1).limit(1).forEach(System.out::println);;
}
}
