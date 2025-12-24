import java.util.Scanner;
public  class IsPrime{
	public static void main(String[] args){
	long n,cnt=0;

	Scanner sc =new Scanner(System.in);

	System.out.println("Enter a Number");
 	n=sc.nextLong();

	for(int i=2; i<=Math.sqrt(n); i++){
	    if(n%i==0)
	        cnt++;
	}
	if(cnt==0)
	System.out.println("Prime Number!!!");
	else
	System.out.println("Not Prime Number!!");
	}
}