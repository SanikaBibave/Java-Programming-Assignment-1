import java.util.Scanner;
public class AreaCircumference{
	public static void main(String[] args){
	int radius;
	double area;
	
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter radius of circle");
	radius=sc.nextInt();

	area=3.14*radius*radius;

	System.out.println("Area of circle is:"+area);
	}
}
 	
	