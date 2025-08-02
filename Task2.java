package internship.com;

import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of subjects");
		int totalSub=sc.nextInt();
		if(totalSub<=0) {
			System.out.println("Invalid number of subjects.");
			return;
		}
		int sum=0;
		int wrong=0;
		int i=1;
		System.out.println("Enter "+totalSub+"  marks out of 100");
		while(i<=totalSub) {
			int mark=sc.nextInt();
			if(mark<0 || mark>100) {
				System.out.println("Invalid mark entered: -10. Marks must be between 0 and 100");
			}
			else{
				sum+=mark;
			
			i++;
			}
		}
		
		float avg_percent=(float)sum/totalSub;
		
		
		
		
	String grade="";
		if(avg_percent>=90 && avg_percent<=100) {
			grade="A+";
		}
		else if(avg_percent>=80 && avg_percent<90) {
			grade="A";
		}
		else if(avg_percent>=70 && avg_percent<80) {
			grade="B";
		}
		else if(avg_percent>=60 && avg_percent<70) {
			grade="C";
		}
		else if(avg_percent>=50 && avg_percent<60) {
			grade="D";
		}
		else if(avg_percent>=40 && avg_percent<50) {
			grade="E";
		}
		else if(avg_percent<40 && avg_percent>=0)
		{
			grade="F";
		}
		else {
			System.out.println("Sorry ...You Don't have entered proper marks.Please check again !");
			wrong=1;
		}
		if(wrong!=1) {
			System.out.println("Your result !!");
		System.out.println("Total Marks :"+sum);
		System.out.println("Total Percentage  :"+avg_percent);
		System.out.println("Grade :"+grade);
		}
		

	}

}
