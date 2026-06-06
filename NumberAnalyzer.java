import java.util.*;

public class NumberAnalyzer {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Choice;


        do {

            System.out.println("==================================");
            System.out.println("Number Analyzer Menu");
            System.out.println("==================================");

            System.out.println("1. Print Numbers 10 to 1");
            System.out.println("2. Print Even/Odd Report");
            System.out.println("3. Check Number Type");
            System.out.println("4. Calculate Sum Between Two Numbers");
            System.out.println("5. Exit Program");

            System.out.println("Choose an option: ");
            Choice = input.nextInt();


            if (Choice == 1) {
                NumberDescending();
            } else if (Choice == 2) {
                EvenOrOdd();
            } else if (Choice == 3) {
                System.out.println("Enter the Number you want to check : ");
                int CheckedNumber = input.nextInt();
                checkNumberType(CheckedNumber);
            } else if (Choice == 4) {
                System.out.println("Enter the First Number : ");
                int Number1 = input.nextInt();
                System.out.println("Enter the Second Number : ");

                int Number2 = input.nextInt();
                calaculateSum(Number1, Number2);
            } else {
                System.out.println("thank you for using out number analyzer system...");
            }
        }while(Choice !=5);
        input.close();

    }
    public static void NumberDescending( ) {

        for( int i = 10; i >= 1; i-- ) {
            System.out.println(i);

        }
    }

    public static void EvenOrOdd( ) {

        for( int i = 1; i <= 10; i++ ) {

            if( i % 2 == 0 ) {
                System.out.println(i + "->" + "Even");
            }
            else{
                System.out.println(i + "->" + "Odd");
            }

        }
    }

    public static void checkNumberType(int Number){

        if (Number >0 ){
            System.out.println("Positive");
        }
        else if(Number < 0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }

    }
    public static void calaculateSum(int Number1 , int Number2) {
        int sum = 0;
        sum = Number1 + Number2;
        System.out.println(sum);

    }

}
