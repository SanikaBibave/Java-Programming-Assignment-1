import java.util.Scanner;
public class Cylinder{
	public static void main(String[] args){

	double radius,height,volume,area;
	
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter radius and height of cylinder");
	radius=sc.nextDouble();
	height=sc.nextDouble();

	volume=3.14*radius*radius*height; 
	area=2*3.14*radius*radius+volume;      

	System.out.println("Volume of cylinder is:"+volume);                    
	System.out.println("Surface area of cylinder is:"+area);
	}
}

	