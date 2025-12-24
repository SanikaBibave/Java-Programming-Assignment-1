import java.util.Scanner;
public class Motion{
	public static void main(String[] args){
	double u,a,t,v,s;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter velocity");
	u=sc.nextDouble();

	System.out.println("Enter Acceleration");
	a=sc.nextDouble();

	System.out.println("Enter time");
	t=sc.nextDouble();

	v=u+a*t;
	System.out.println("Final velocity is:"+v);

	s=u*t+0.5*a*t*t;
	System.out.println("Distance Travelled is:"+s);
	}
}
 