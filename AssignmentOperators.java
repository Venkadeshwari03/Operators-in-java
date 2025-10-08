package Operators;
import java.util.Scanner;
public class AssignmentOperators {
	public static void main(String args[]) {
		Scanner a=new Scanner(System.in);
		int b=a.nextInt();
		int c=a.nextInt();
		System.out.println(b);
		System.out.println(c+=3);
		System.out.println(b-=4);
		System.out.println(c/=3);
		System.out.println(b%=5);
		System.out.println(c&=3);
	}

}
