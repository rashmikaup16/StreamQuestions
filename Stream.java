package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.stream.Collectors;

public class Stream {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee(1, "Ravi", 30, "IT", 50000, 5),
				new Employee(2, "Asha", 24, "HR", 45000, 2), new Employee(3, "John", 35, "IT", 70000, 8),
				new Employee(4, "Neha", 29, "HR", 55000, 5));
		// CheckByName_Java8

		boolean exists = employees.stream().anyMatch(e -> e.getName().equals("Rashmi"));
		System.out.println(exists);
//17. CountByAge_Java8

		Map<Integer, Long> countByAge = employees.stream()
				.collect(Collectors.groupingBy(Employee::getAge, Collectors.counting()));
		System.out.println(countByAge);

// FilterOnAge_Java8
		employees.stream().filter(e -> e.getAge() >= 30).forEach(System.out::println);
//JoinName_Java8
		String names = employees.stream().map(e -> e.getName()).collect(Collectors.joining(","));
		System.out.println(names);
//calculateAvarageSal
		double avgSalary = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
		System.out.println(avgSalary);
		// SortExample_Java8
		System.out.println("-----------SortExample_Java8-----");
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Employee::getName))
				.forEach(System.out::println);

		System.out.println("-------------------FilterMapExample1---------------");
		List<String> namesList = Arrays.asList("ravi", "asha", "john", "rashmi");
		namesList.stream().filter(s -> s.startsWith("r")).map(String::toUpperCase).forEach(System.out::println);

		System.out.println("----------String joiner--------");
		StringJoiner joiner = new StringJoiner(", ", "[", "]");// delimiter,prefix,suffix

		joiner.add("Java");
		joiner.add("Spring");
		joiner.add("Kafka");

		System.out.println(joiner);

		System.out.println("----------------------EmployeeAvgSalByDept-------------------");
		employees.stream()
				.collect(
						Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
				.forEach((k, v) -> System.out.println(k + ":" + v));

		System.out.println("--------------EmployeeDeptCountExample------------------");
		employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
				.forEach((k, v) -> System.out.println(k + ":" + v));

		System.out.println("--------29. OldestAgeEmployeeExample---------");
		Employee agedEmployee=employees.stream().max(Comparator.comparing(Employee::getAge)).orElse(null);
		System.out.println(agedEmployee);
		System.out.println("--------------SecondHighestSalary--------------");
		double secondhighestSalary=employees.stream().map(Employee::getSalary).distinct().skip(1).findFirst().orElse(null);
		System.out.println(secondhighestSalary);
		System.out.println("------------WorkingExpExample--------------");
		employees.stream().filter(e->e.getExperience()>4).forEach(System.out::println);
		System.out.println("---------- YoungestEmplExample-----------");
		Employee youngestEmployee=employees.stream().min(Comparator.comparing(Employee::getAge)).orElse(null);
		System.out.println(youngestEmployee);
		
		
		System.out.println("----------return the top 3 highest-paid active employees by department----------");
		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
		.limit(3).forEach(e->System.out.println(e));
		System.out.println("----------highest salary department wise in stream----------");
		Map<String, Optional<Employee>> highestSalaryDeptwise=employees.stream()
		.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
		highestSalaryDeptwise.forEach((dept,emp)->System.out.println(dept+" "+emp.get().getSalary()));
	}

}
