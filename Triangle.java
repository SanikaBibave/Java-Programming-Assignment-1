import java.util.Scanner;

public class Triangle{
    public static void main(String[] args) {
	int a,b,c;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 3 Number");
	a=sc.nextInt();
	b=sc.nextInt();
	c=sc.nextInt();
	if(a+b>c && a+c>b && b+c>a)
	  System.out.println("Triangle is valid");
	else
	  System.out.println("Triangle is not valid");
	}
}

