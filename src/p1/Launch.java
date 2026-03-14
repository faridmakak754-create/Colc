package p1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Launch {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner (System.in);
		
		ArrayList<Object> al=new ArrayList<>();
		
		System.out.println("Enter number of Element");
		
		int n=scan.nextInt();
		scan.nextLine();
		
		System.out.println("Enter Elements (number, text etc.)");
		
		for( int i=0;i<n; i++)
		{
			String input=scan.nextLine();
			
			Object value;
			if (input.matches("-?\\d+")) { // Integer
			    value = Integer.parseInt(input);
			} else if (input.matches("-?\\d+\\.\\d+")) { // Double
			    value = Double.parseDouble(input);
			} else if (input.equalsIgnoreCase("true") || input.equalsIgnoreCase("false")) { // Boolean
			    value = Boolean.parseBoolean(input);
			} else {
			    value = input; // String
			}

			al.add(value);
			
			
			
		}
		System.out.println(al);
		
		
		
		
		
		
		
	}

}
