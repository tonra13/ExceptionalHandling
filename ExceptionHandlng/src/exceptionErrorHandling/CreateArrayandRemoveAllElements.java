package exceptionErrorHandling;

import java.util.ArrayList;

public class CreateArrayandRemoveAllElements {

	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Mango");

        System.out.println("Before clearing: " + list);

        list.clear();   // Remove all elements

        System.out.println("After clearing: " + list);

	}

}
