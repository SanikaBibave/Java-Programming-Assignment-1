import java.util.Scanner;
public class Cubiod{
	public static void main(String[] args){
	double l,h,b;
	double area,volume;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter Length ");
	l=sc.nextDouble();

	System.out.println("Enter height");
	h=sc.nextDouble();

	System.out.println("Enter breadth");
	b=sc.nextDouble();

	area=2*(l*b+l*h+b*h);	
	System.out.println("Surface area of cuboid is:"+area);
	volume=l*b*h;
	System.out.println("volume of cuboid is:"+volume);
	}
}

	