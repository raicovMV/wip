package JT;

public class Arrays {
    public static void main(String[] args) {int number = 10;
       int[] numbers = new int[5];
       numbers[0] = 22;
       numbers[1] = 33;
       for (int i = 2; i < numbers.length; i++) {
           numbers[i] = i*2;
       }
       for (int i=0;i<numbers.length;i++) {
           System.out.println(numbers[i]);
       }
        System.out.println();

       int[] numbers2 = {1,2,3,4,5};
       for (int i=0;i<numbers2.length;i++) {
           System.out.println(numbers2[i]);
       }


    }
}
