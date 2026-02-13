package exceptionErrorHandling;

import java.util.Scanner;

public class ArrayIndexOutOfBounds {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30};
        String str = "Java";

        int arrayIndex;
        int stringIndex;

       
        System.out.print("Enter array index: ");
        if (sc.hasNextInt()) {
            arrayIndex = sc.nextInt();
        } else {
            System.out.println("Error: Please enter a valid integer for array index.");
            sc.close();
            return;
        }

        
        System.out.print("Enter string index: ");
        if (sc.hasNextInt()) {
            stringIndex = sc.nextInt();
        } else {
            System.out.println("Error: Please enter a valid integer for string index.");
            sc.close();
            return;
        }

        
        if (arrayIndex >= 0 && arrayIndex < arr.length) {
            System.out.println("Array element: " + arr[arrayIndex]);
        } else {
            System.out.println("Error: ArrayIndexOutOfBoundsException - Invalid array index");
        }

        
        if (stringIndex >= 0 && stringIndex < str.length()) {
            System.out.println("String character: " + str.charAt(stringIndex));
        } else {
            System.out.println("Error: StringIndexOutOfBoundsException - Invalid string index");
        }

        sc.close();
    }
}
