import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){

        // JAVA SLOT MACHINE

        // DECLARE VARIABLES
        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet ;
        int payOut;
        String []row;
        String playAgain;

        //DISPLAY WELCOME MESSAGE
        System.out.println("**************************");
        System.out.println("Welcome to Java Slot");
        System.out.println("Symbols:  🍒 🍑 🍎 🍓 🍌");
        System.out.println("**************************");

        //play game if balance > 0
        while (balance > 0){
            System.out.println("current balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            // verify if bet > balance

            if (bet > balance){
                System.out.println("INSUFFICIENT FUNDS");
                continue;

                // bet > 0
            } else if (bet <= 0 ) {
                System.out.println("bet must be greater than 0");
                continue;
            }
            // subtract bet from balance
            else{
                balance-=bet;

            }
            //spin our row
            System.out.println("Spinning....");
           row = spinRow();
           printRow(row);
          payOut= getPayout(row,bet);

          if (payOut>0){
              System.out.println("You won $" +payOut);
              balance += payOut;
          }else{
              System.out.println("sorry you lost");
          }

            System.out.print("Do you want to play again(y/n)?: ");
          playAgain = scanner.nextLine().toUpperCase();

          if (!playAgain.equalsIgnoreCase("Y")){
              break;
          }

        }

        System.out.println("Game over! final balance: " + balance);
        scanner.close();
    }

    static  String[] spinRow(){


        String[] symbols = { "🍒","🍑","🍎","🍓","🍌"};
        String[] row = new String[3];
        Random random =  new Random();



        for (int i = 0; i <3 ; i++) {
            row[i]=symbols[random.nextInt(symbols.length)];
        }

        return  row;
    }

    static  void printRow(String[] row){
        System.out.println("***************");
        System.out.println(" "+ String.join(" | ", row));
        System.out.println("***************");
    }

    static  int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch (row[0]){
                case "🍒" -> bet *3;
                case "🍑" -> bet *4;
                case "🍎" -> bet *5;
                case "🍓" -> bet *10;
                case "🍌" -> bet *20;
                default -> 0;
            };
        }
       else if(row[0].equals(row[1]) ){
            return switch (row[0]){
                case "🍒" -> bet *2;
                case "🍑" -> bet *3;
                case "🍎" -> bet *4;
                case "🍓" -> bet *5;
                case "🍌" -> bet *10;
                default -> 0;
            };
        }
        else if(row[1].equals(row[2]) ){
            return switch (row[1]){
                case "🍒" -> bet *2;
                case "🍑" -> bet *3;
                case "🍎" -> bet *4;
                case "🍓" -> bet *5;
                case "🍌" -> bet *10;
                default -> 0;
            };
        }
        return 0;
    }
}
