import java.util.Scanner;

public class Exercise1{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter English Marks");
		double english_marks = sc.nextInt();

		System.out.println("Enter Hindi Marks");
		double hindi_marks = sc.nextInt();

		System.out.println("Enter Maths Marks");
		double Maths_marks = sc.nextInt();

		System.out.println("Enter Science Marks");
		double Science_marks = sc.nextInt();

		System.out.println("Enter SSC Marks");
		double SSC_marks = sc.nextInt();

		double sum = english_marks+hindi_marks+Maths_marks+Science_marks+SSC_marks;

		System.out.println((sum/500)*100);
	}
}