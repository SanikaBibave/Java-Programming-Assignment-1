import java.util.Scanner;
public class SumOfNumber{
	public static void main(String[] args){
	int n;
	int sum=0;

        Scanner sc=new Scanner(System.in);

	System.out.println("Enter a Number");
	n=sc.nextInt();

	for(int i=0;i<=n;i++){
	   sum+=i;
	}
	System.out.println("Sum of Number is"+sum);
	}
}
	