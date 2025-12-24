import java.util.Scanner;
public class Temperature{
	public static void main(String[] args){
	double temp;
	double celsius,kelvin;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter  temperature in Fahrenheit");
 	temp=sc.nextDouble();

	celsius=(5.0/9)*(temp-32);

	System.out.println("Temperature in Celcius is:"+celsius);
	kelvin=celsius+273.15;

	System.out.println("Temperature in Kelvin is:"+kelvin);
	}
}