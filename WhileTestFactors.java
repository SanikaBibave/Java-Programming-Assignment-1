import java.util.Scanner;
 
public class WhileTestFactors{
	public static void main(String[] args){
	int n;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter a Number");
	n=sc.nextInt();

        int i=1;
        while(i<=n){
	 if(n%i==0){
	 System.out.println(i);
	}
	 i++;
      }
   }
}
	