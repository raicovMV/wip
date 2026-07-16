package JT;

public class Arrays_of_String {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        numbers[0] = 10;
        String[] strings = new String[3];
        strings[0] = "a";
        strings[1] = "b";
        strings[2] = "c";
        System.out.println(strings[0]);
        System.out.println(strings[2]);
        System.out.println();

        for(int j=0;j<strings.length;j++){
            System.out.println(strings[j]);
        }
        System.out.println( );
        for(String conteiner: strings){
            System.out.println(conteiner);
        }
        System.out.println();
        int[] numbers1 = {1,2,3,4,5};
        int sum = 0;
        for (int x : numbers1) {
            sum = sum+x;
            System.out.println(sum);
        }
        System.out.println();
        System.out.println(sum);
        System.out.println();

        int value = 0;
        String s = null;
        System.out.println(s);



    }
}
