package Operators;
import java.util.Scanner;
public class LogicalOperators {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		boolean g=s.nextBoolean();
		boolean h=s.nextBoolean();
		System.out.println("g&&h: "+(g&&h));
		System.out.println("g||h: "+(g||h));
		System.out.println("!(g&&h): "+(!(g&&h)));
	}

}
