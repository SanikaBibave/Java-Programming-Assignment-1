import java.util.Scanner;
public class IfElse2{
	public static void main(String[] args){
	int a,b,c;

	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter 3 number");
	a=sc.nextInt();
	b=sc.nextInt();
	c=sc.nextInt();
	
	if(a>b){
	  b=a;
	  System.out.println("max no is"+c);
	}else if(c>b){
	        b=c;
	       System.out.println("max no is"+a);
	}else{
	   System.out.println("max no is "+b);
	}}
}
