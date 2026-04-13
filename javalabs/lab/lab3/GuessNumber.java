import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

	public static void main(String[] args) throws IOException {	
		Scanner reader = new Scanner(System.in); //Creates an object to read user input
		Random rand = new Random(); //Creates an object from Random class
		int number =rand.nextInt(100); //generates a number between 0 and 99
		
		
		System.out.println("Hi! I'm thinking of a number between 0 and 99.");
		System.out.print("Can you guess it: ");
		
		int guess = reader.nextInt(); //Read the user input
		int counter = 1;
		while (number != guess && guess != -1){
			System.out.println("sorry");
			if(guess < number){
				System.out.println("mine is greater than your guess");
			}
			else{
				System.out.println("mine is less than your guess");
			}
			System.out.println("Type -1 to quit or guess another");
			guess = reader.nextInt();
			counter ++;
			//couter = counter + 1
		}

		if(guess == number) {
			System.out.println("congratulations! you won after " +counter+ " attempts");
		}
		else {
			System.out.println("sorry, the number was "+number);
		}
		reader.close(); //Close the resource before exiting
	}
	
	
}