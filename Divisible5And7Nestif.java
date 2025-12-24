import java.util.Scanner;
public class Divisible5And7Nestif{
	public static void main(String[] args){
	int a;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	a=sc.nextInt();
	if(a%5==0)
	   if(a%7==0)
	    System.out.println("Number is divisible by 5 and 7 ");
	   else
	    System.out.println("Number is divisible by 5 not 7");
	else
	  System.out.println("Not divisible by 5");
	}
}