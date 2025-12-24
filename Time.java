import java.util.Scanner;

public class Time{
	public static void main(String[] args){
	        int hr,min,sec;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter hour");
		hr=sc.nextInt();
		System.out.println("Enter Minute");
		min=sc.nextInt();
		System.out.println("Enter Seconds");
		sec=sc.nextInt();

		if(hr>=0 && hr<=60  && min>=0 && min<=60 && sec>=0 && sec<=60 )
			System.out.println("Time is valid");
		else
			System.out.println("Time is not valid");
		}
}

		

	
	 