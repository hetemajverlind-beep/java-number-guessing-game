import java.util.*;
public class Randomgame{
	public static void main(String[] args){
	
	Random random = new Random();
	Scanner scan = new Scanner(System.in);
	
	int guess;
	int count = 0;
	int randomnum = random.nextInt(1,101);
	System.out.println("RANDOM NUMBER GAME");
	System.out.println("Gjeje numrin e sakt nga 1-100 :");
	
	do{
		System.out.print("Guess the number :");
		guess = scan.nextInt();
		count++;
		if(guess < randomnum){
			System.out.println("NUMER I VOGEL !PROVO PERSERI :");
		
		}
		else if(guess > randomnum){
			System.out.println("NUMER I MADHE !PROVO PERSERI :");
			
		}
		else{
			System.out.println("NUMERI I SAKT! :" + guess);
			System.out.println("ATTEMPS :"+count);
		}
	}
	while(guess != randomnum);
	
	
	
	
	
	
	}











}