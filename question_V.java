public class question_V {
    public static void main(String[] args) {
        double[][] matrice1 = {{3,-4}, {5,-6,-7}};
        double[][] matrice2 = {{3,4,2,2}, {-3,4,-9,7}};
        double[][] matrice3 = {{3,4,-2,2}, {3,4,-9,7}, {-9,-8,8}};

        double minimum1 = getMinimum1(matrice1);

        double minimum2 = getMinimum2(matrice2);

        double minimum3 = getMinimum3(matrice3);
        
        output(minimum1, minimum2, minimum3);
    }

    private static void output(double minimum1, double minimum2, double minimum3) {
        System.out.println("The minimum number of the first matrice is: " + minimum1);
        System.out.println("The minimum number of the second matrice is: " + minimum2);
        System.out.println("The minimum number of the third matrice is: " + minimum3);
    }

    private static double getMinimum1(double[][] matrice1) {
        double minimum1 = matrice1[0][0];
        for(int i = 0; i < matrice1.length; i++)
        {
            for(int k = 0; k < matrice1[i].length; k++)
            {
                if(matrice1[i][k] < minimum1)
                minimum1 = matrice1[i][k];
            }
        }
        return minimum1;
    }

    private static double getMinimum2(double[][] matrice2) {
        double minimum2 = matrice2[0][0];
        for(int i = 0; i < matrice2.length; i++)
        {
            for(int k = 0; k < matrice2[i].length; k++)
            {
                if(matrice2[i][k] < minimum2)
                minimum2 = matrice2[i][k];
            }
        }
        return minimum2;
    }

    private static double getMinimum3(double[][] matrice3) {
        double minimum3 = matrice3[0][0];
        for(int i = 0; i < matrice3.length; i++)
        {
            for(int k = 0; k < matrice3[i].length; k++)
            {
                if(matrice3[i][k] < minimum3)
                minimum3 = matrice3[i][k];
            }
        }
        return minimum3;
    }
}