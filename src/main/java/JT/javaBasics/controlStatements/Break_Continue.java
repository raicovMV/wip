package JT.javaBasics.controlStatements;

public class Break_Continue {
    public static void main(String[] args) {

//        int number = 0;
//        while (true){
//            System.out.println(number);
//            number++;
//        }
        //--Break
//        int number2 = 0;
//        while (true){
//            if(number2 == 15){break;}
//            System.out.println(number2);
//            number2++;
//        }
//        System.out.println("Cycle was interrupted with the number: " + number2);

        //--Continue
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0){continue;}
            System.out.println("even number is: " + i);

        }


    }
}
