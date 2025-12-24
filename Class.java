import java.util.Scanner;

public class Class{
	public static void main(String[] args){
	int TotalMarks;
	int s1,s2,s3;
	float average;

	Scanner sc=new Scanner(System.in);
	System.out.println("Enter marks of 3 Subjects");
	s1=sc.nextInt();
	s2=sc.nextInt();
	s3=sc.nextInt();

	TotalMarks=s1+s2+s3;
	average=TotalMarks/3;
	System.out.println("Total Marks of subject is" +TotalMarks);
	System.out.println("Average of Marks is" +average);

	if(average>=60)
	        System.out.println("Class is= 1st Class");
	else if(average>=50)
        	System.out.println("Class is= 2nd Class");   
	else if(average>=40)
		System.out.println("Class is= pass Class");
	else
		System.out.println("Fail");
	}
}

	