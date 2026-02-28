import java.util.Scanner;
import java.util.Random;

public class Game1 {
    public static void main(String [] args) {
        // Rock, paper, scissors game
 Scanner sc = new Scanner(System.in);
 Random choice = new Random();

 System.out.println("Enter 1 for rock");
 System.out.println("Enter 2 for paper");
 System.out.println("Enter 3 for Scissors");

 int userchoice = sc.nextInt();

 int computerchoice = choice.nextInt(3) + 1;

 System.out.println("computer choose:" + computerchoice);

 if(userchoice == computerchoice) {
    System.out.println("Its a Draw");
 }
 else if ((userchoice == 1 && computerchoice == 3) ||
         (userchoice == 2 && computerchoice == 1) ||
         (userchoice == 3 && computerchoice == 2)) {
            System.out.println("You Win!!");
         }
else{
    System.out.println("Computer wins!");
}
sc.close();


    }
}