import java.util.Scanner;
public class ArithandHarmo{
	public static void main(String[] args){
	int a,b;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter 2 Number to calculate Arithmetic and Harmonic mean");
	a=sc.nextInt();
	b=sc.nextInt();

	double Am=(a+b)/2;
	System.out.println("Arithmetic mean is:"+Am);
	double Hm=(a*b/(a+b));
	System.out.println("Harmonic mean is:"+Hm);
	}
}