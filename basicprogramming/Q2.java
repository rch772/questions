package basicprogramming;
import java.util.Scanner;


public class Q2 {

	public static void main(String[] args) {
		Scanner s =  new Scanner(System.in);
		
		System.out.println("Enter name :");
		String name = s.nextLine();
		
		System.out.println("Enter roll no. :");
		int rollno = s.nextInt();
		
		System.out.println("Enter age: ");
		int age = s.nextInt();
		
		System.out.println("Enter gender: ");
		char gender = s.next().charAt(0);
		
		System.out.println("Enter percentage: ");
		 float percentage = s.nextFloat();
		 
		 System.out.println("--- Student details ---");
		 System.out.println("Name :"+ name);
		 System.out.println("Roll no. : "+ rollno);
		 System.out.println("age :C"+age);
		 System.out.println("gender :C"+ gender);
		 System.out.println("percentage : "+percentage);
	}

}
