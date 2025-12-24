import java.util.Scanner;
public class ProfitAndLoss{
	public static void main(String[] args){
 	float cp,sp;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Cost price");
	cp=sc.nextFloat();
	System.out.println("Enter Selling price");
	sp=sc.nextFloat();
	if(sp>cp)
	  System.out.println("Profit");
	else if(cp>sp)
	  System.out.println("Loss");
	else 
	  System.out.println("No Profit and No Loss");
	}
}
	
