package exceptionErrorHandling;

import java.util.TreeMap;

public class TreeMapProgram {

	public static void main(String[] args) {
		
		TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(101, "John");
        employees.put(102, "Alice");
        employees.put(103, "David");
        employees.put(104, "Bob");

        System.out.println("Employees in alphabetical order:");

        employees.values()
                 .stream()
                 .sorted()
                 .forEach(System.out::println);

	}

}
