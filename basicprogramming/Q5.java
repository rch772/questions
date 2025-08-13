package basicprogramming;

import java.util.Scanner;


public class Q5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);


System.out.println("Enter a character: ");

char a = sc.next().charAt(0);
int asciiValue = (int) a;
System.out.println("asciiValue :"+asciiValue);

System.out.println("Enter ascii value (integer) : ");

int character = sc.nextInt();
char c= (char) character;

System.out.print("character value of ascii integer: "+c);




	}

}
