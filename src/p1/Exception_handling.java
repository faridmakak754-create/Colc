package p1;

import java.util.Scanner;


public class Exception_handling
{
	public static void main(String[]args) 
	{	
		Scanner scan =new Scanner(System.in);
		
		try {
			
			System.out.println("Enter your username");
			String user=scan.nextLine();
			
			System.out.println("Enter your password");
			int pass=scan.nextInt();
			
			if(user.equals("farid@123") && pass==12345)
			{
				System.out.println("Login Success");
			}
			else {
				System.out.println("failed");
			}	
			
		}
		catch(Exception e) {
			
			System.out.println("Invalid input type");
		}
		
	}
}