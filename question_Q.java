public class question_Q {
    public static void main(String[] args) {
        double[][] matrice1 = {{3,-4}, {5,-6,-7}};
        double[][] matrice2 = {{3,4,2,2}, {-3,4,-9,7}};
        double[][] matrice3 = {{3,4,-2,2}, {3,4,-9,7}, {-9,-8,8}};

        double maximum1 = matrice1[0][0];
        int row1 = 0;
        int column1 = 0;
        for(int i = 0; i < matrice1.length; i++)
        {
            for(int k = 0; k < matrice1[i].length; k++)
            {
                if(matrice1[i][k] > maximum1)
                {
                    maximum1 = matrice1[i][k];
                    row1 = i;
                    column1 = k;
                }
            }
        }

        double maximum2 = matrice2[0][0];
        int row2 = 0;
        int column2 = 0;
        for(int i = 0; i < matrice2.length; i++)
        {
            for(int k = 0; k < matrice2[i].length; k++)
            {
                if(matrice2[i][k] > maximum2)
                {
                    maximum2 = matrice2[i][k];
                    row2 = i;
                    column2 = k;
                }
            }
        }

        double maximum3 = matrice3[0][0];
        int row3 = 0;
        int column3 = 0;
        for(int i = 0; i < matrice3.length; i++)
        {
            for(int k = 0; k < matrice3[i].length; k++)
            {
                if(matrice3[i][k] > maximum3)
                {
                    maximum3 = matrice3[i][k];
                    row3 = i;
                    column3 = k;
                }
            }
        }

        output(maximum1, row1, column1, maximum2, row2, column2, maximum3, row3, column3);
    }

    private static void output(double maximum1, int row1, int column1, double maximum2, int row2, int column2,
            double maximum3, int row3, int column3) {
        System.out.printf("The row and column index of the max number of first matrice" + 
        "and itself is: %.1f (%d , %d)\n",maximum1,row1,column1);
        System.out.printf("The row and column index of the max number of second matrice" + 
        "and itself is: %.1f (%d , %d)\n",maximum2,row2,column2);
        System.out.printf("The row and column index of the max number of third matrice" + 
        "and itself is: %.1f (%d , %d)\n",maximum3,row3,column3);
    }
}
