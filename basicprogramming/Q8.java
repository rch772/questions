package basicprogramming;

import java.util.Scanner;

public class Q8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.print("Enter en integer: ");
int a = sc.nextInt();
if(a % 3==0 && a % 5 ==0) {
	System.out.print("yes , it is divisible by 3 and 5 ");
}else {
	System.out.print("no, it is not ");
}
	}

}
