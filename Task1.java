package internship.com;

import java.util.Random;
import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println();
		
		do {
			System.out.println("You have 10 chances");
			
			Random random_num=new Random();
			int num=random_num.nextInt(100)+1;
			int correct=0;
			int attempt=0,not_found=0;
			while(correct!=1) {
				if(attempt>10) {
					not_found=1;
					break;
					
				}
				System.out.println("Enter your number");
				int number=sc.nextInt();
				if(number==num) {
					correct=1;
					System.out.println("You have guessed the correct number");
				}
				else if(number>num) {
					System.out.println("You entered greater than expected number");
				}
				else {
					System.out.println("You entered less than expected number");
					
				}
			
				attempt++;
			}
			if(not_found==1) {
				System.out.println("OOPS!! you loose the game");
			}
			int score = 100 - (attempt- 1) * 10;
			System.out.println("Your score : "+score);
			
			System.out.println("you want to play more rounds?(0.No\n1.Yes)");
		}while(sc.nextInt()==1);

	}

}