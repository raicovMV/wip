package JT;

public class Multidimensional_arrays {
    public static void main(String[] args) {
        int [] numbers1 = {1,2,3,4,5};
        System.out.println(numbers1 [1]);
        /*odnomernii massiv
        1,2,3,4,5,0,-1,-2
        *dvuhmernii massive
        156
        378
        269
        *obrasieaemsec 7 v dvuhmernom massive [1][1]
         */
        System.out.println();
        int [][] matrice = {{1,2,3,4,5},
                            {6,7,8,9,10},
                            {11,12,13,14,15}};
        System.out.println(matrice[1][0]); //[row][column]
        System.out.println();
        for (int i=0;i<matrice.length;i++) {
            for (int j=0;j<matrice[i].length;j++) {
                System.out.print(matrice[i][j]+" ");
            }
//            System.out.println();
        }
        System.out.println();

        String[][] stringMassive = new String [2][3];
        stringMassive [0][1] = "Hello";
        System.out.println(stringMassive[0][1]);


    }
}
