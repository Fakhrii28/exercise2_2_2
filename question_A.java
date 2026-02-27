public class question_A {
    public static void main(String[] args) {
        double[][] matrice1 = {{3,4}, {5,6,7}};
        double[][] matrice2 = {{3,4,2,2}, {3,4,9,7}};
        double[][] matrice3 = {{3,4,2,2}, {3,4,9,7}, {9,8,8}};

        double sumOfSquares1 = getSumOfSquares1(matrice1);

        double sumOfSquares2 = getSumOfSquares2(matrice2);

        double sumOfSquares3 = getSumOfSquares3(matrice3);

        output(sumOfSquares1, sumOfSquares2, sumOfSquares3);
    }

    private static void output(double sumOfSquares1, double sumOfSquares2, double sumOfSquares3) {
        System.out.println("The sum of the squares of the numbers of matrice 1 is: " + sumOfSquares1);
        System.out.println("The sum of the squares of the numbers of matrice 2 is: " + sumOfSquares2);
        System.out.println("The sum of the squares of the numbers of matrice 3 is: " + sumOfSquares3);
    }

    private static double getSumOfSquares3(double[][] matrice3) {
        double sumOfSquares3 = 0;
        for(int i = 0; i < matrice3.length; i++)
        {
            for(int k = 0; k < matrice3[i].length; k++)
            {
                sumOfSquares3 += Math.pow(matrice3[i][k], 2);
            }
        }
        return sumOfSquares3;
    }

    private static double getSumOfSquares2(double[][] matrice2) {
        double sumOfSquares2 = 0;
        for(int i = 0; i < matrice2.length; i++)
        {
            for(int k = 0; k < matrice2[i].length; k++)
            {
                sumOfSquares2 += Math.pow(matrice2[i][k], 2);
            }
        }
        return sumOfSquares2;
    }

    private static double getSumOfSquares1(double[][] matrice1) {
        double sumOfSquares1 = 0;
        for(int i = 0; i < matrice1.length; i++)
        {
            for(int k = 0; k < matrice1[i].length; k++)
            {
                sumOfSquares1 += Math.pow(matrice1[i][k], 2);
            }
        }
        return sumOfSquares1;
    }
}
