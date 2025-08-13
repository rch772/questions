package basicprogramming;
import java.util.Scanner;

public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);

System.out.println("Input an integer : ");
int intValue = sc.nextInt();
long longValue = (long) intValue;
System.out.println("long value : "+longValue);
float f_value = (float) longValue;
System.out.println("float value : "+f_value);


if(intValue==(int) f_value) {
	System.out.println("data not lost");
}else {
	System.out.println("data might be lost");
}
	}
}
