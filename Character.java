import java.util.Scanner;
public class Character{
	public static void main(String[] args){
	char ch,prev,next;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter any character");
	ch=sc.next().charAt(0);

	prev=(char)(ch-1);
	next=(char)(ch+1);

	System.out.println("The previous character is:"+prev);
	System.out.println("the next character is:"+next);
	}
}

	