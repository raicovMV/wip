package JT.javaBasics.controlStatements;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner keyboardInput = new Scanner(System.in);
        System.out.println("Enter the number you want to enter: ");
        int age = keyboardInput.nextInt();
//      String age = keyboardInput.nextLine();
        switch (age) {
            case 0: //"zero"
                System.out.println("you born");
                break;
            case 7://"seven"
                System.out.println("you go to school");
                break;
            case 18://"eighteen"
                System.out.println("you finished school");
                break;
                default:
                    System.out.println("you entered an invalid age");
        }

    }

}
