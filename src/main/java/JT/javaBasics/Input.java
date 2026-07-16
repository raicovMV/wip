package JT.javaBasics;

import java.util.Scanner;

public class Input {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write the text");
        String string = sc.nextLine();
        System.out.println("Your input is: " + string);

        System.out.println("Text a number");
        int x = sc.nextInt();
        System.out.println("Your input is: " + x);

    }
}