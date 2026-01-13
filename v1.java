import java.util.Random;
import java.util.Scanner;
public class v1 {
    public static void main(String[] args) {
        // generating number
        Random r = new Random();

        int r2;
        Scanner sc = new Scanner(System.in);

        String  choice;
        do{
            int r1 = r.nextInt(100)+1;
            int count = 0;
            System.out.println("I'm thinking of a number between 1 and 100. Try to guess it!");



            do {System.out.println("enter your guess: ");
                r2 = sc.nextInt();
                if(r2>=1&&r2<=100){
                    count++;
                    if(r2>r1){
                        System.out.println("too high");
                    }
                    else if(r2<r1){
                        System.out.println("too low");
                    }
                    else{
                        System.out.println("congratulations! you got it");
                        System.out.println("it took you: "+ count+" attempts");
                        break;
                    }
                }
                else{
                    System.out.println("enter a number between 1 and 100 please");
                }


            }while(count<10);
            if(count==10){
                System.out.println("sorry no of attempts are over ! better luck next time ");
                System.out.println("the number was : "+r1);
            }
            System.out.println("Wanna play again");
            System.out.println("yes/no");
            choice = sc.next();
        }while(choice.equals("yes"));


    }
}
