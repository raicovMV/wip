package JT.javaBasics.loops;

import java.util.Scanner;

public class DoWhile {

    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in); //While ex.
//        System.out.println("Enter a number 5");
//        int numberValue = scanner.nextInt();
//        while (numberValue !=5) {
//            System.out.println("Enter a number 5");
//            numberValue = scanner.nextInt();
//        }
//        System.out.println("Your number is: " + numberValue);

        Scanner sc = new Scanner(System.in); //Do while ex.
        int numberValue;
        do {
            System.out.println("Enter a number 5");
            numberValue = sc.nextInt();
        }while (numberValue !=5);

        System.out.println("Your number is: " + numberValue);

    }
}
