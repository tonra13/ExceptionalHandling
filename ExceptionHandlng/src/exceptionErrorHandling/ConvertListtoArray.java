package exceptionErrorHandling;

import java.util.ArrayList;
import java.util.List;

public class ConvertListtoArray {

	public static void main(String[] args) {
		
		 List<String> list = new ArrayList<>();

	        list.add("Java");
	        list.add("Selenium");
	        list.add("TestNG");

	        String[] array = list.toArray(new String[0]);

	        System.out.println("Array elements:");

	        for (String s : array) {
	            System.out.println(s);
	        }

	}

}
