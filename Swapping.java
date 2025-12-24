import java.util.Scanner;
public class Swapping{
	public static void main(String[] args){
	int a,b,temp;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter 2 Number for swapping");
	a=sc.nextInt();
	b=sc.nextInt();

	System.out.println("Before Swapping");
	System.out.println("a="+a);
	System.out.println("b="+b);

	System.out.println("After Swapping");
	temp=a;
	a=b;
	b=temp;
	System.out.println("a="+a);
	System.out.println("b="+b);
	}
}


	