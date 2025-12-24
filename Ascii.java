import java.util.Scanner;
public class Ascii{
	public static void main(String[] args){
	char ch;

	Scanner sc=new Scanner(System.in);

	System.out.println("Enter any character");
	ch=sc.next().charAt(0);
	int ascii=(int)ch;
	System.out.println("Ascii value of ch is:"+ascii);
	}
}