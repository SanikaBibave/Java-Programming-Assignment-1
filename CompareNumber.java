import java.util.Scanner;

public class CompareNumber{
    public static void main(String[] args) {
	int a,b;
	Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 Number");
	a=sc.nextInt();
	b=sc.nextInt();
	if(a>b){
	  System.out.println(a+" is greater");
	
	}else if(b>a){
	  System.out.println(b+"is greater");
	}else if(a==b){
	  System.out.println("number is equal");
	}else{
	  System.out.println("Number is not equal ");
	}
     }
}
