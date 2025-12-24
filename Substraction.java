import java.util.Scanner;
	
public class Substraction{
    public static void main(String []args){
	int a,b;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter 2 Number");
	a=sc.nextInt();
	b=sc.nextInt();
	
	System.out.println("Substraction is"+(a-b));
	}
}