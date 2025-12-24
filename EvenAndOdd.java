import java.util.Scanner;
public class EvenAndOdd{
	public static void main(String[] args){
	int num ;
	String Result;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter a number");
	num=sc.nextInt();

        Result=(num%2==0)?"Even":"Odd";
	System.out.println("Result="+Result);

	}
}