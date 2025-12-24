import java.util.Scanner;

public class VowelAndConsonant {
    public static void main(String[] args) {
	char ch;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter character in lower case");
	ch=sc.next().charAt(0);

	if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	  System.out.println("character is vowel");
	else
	   System.out.println("Character is consonant");
	}
}
