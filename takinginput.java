import java.util.Scanner;

public class takinginput{
	public static void main(String[] args){
		// System.out.println("Taking Input from the User");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		float c = sc.nextFloat();
		System.out.println(a+b+c);
	}
}

/*
nextInt() - takes integers as input
nextFloat() - takes float as input
next() - takes only a word
nextLine() - takes and entire line.
*/
