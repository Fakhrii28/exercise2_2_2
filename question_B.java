public class question_B {
    public static void main(String[] args) {
        double[][] matrice1 = {{3,-4}, {5,-6,-7}};
        double[][] matrice2 = {{3,4,2,2}, {-3,4,-9,7}};
        double[][] matrice3 = {{3,4,-2,2}, {3,4,-9,7}, {-9,-8,8}};

        double productOfPositives1 = getProductOfPositives1(matrice1);

        double productOfPositives2 = getProductOfPositives2(matrice2);

        double productOfPositives3 = getProductOfPositives3(matrice3);

        output(productOfPositives1, productOfPositives2, productOfPositives3);
    }

    private static void output(double productOfPositives1, double productOfPositives2, double productOfPositives3) {
        System.out.println("The product of positive numbers of first matrice is: " + productOfPositives1);
        System.out.println("The product of positive numbers of second matrice is: " + productOfPositives2);
        System.out.println("The product of positive numbers of third matrice is: " + productOfPositives3);
    }

    private static double getProductOfPositives3(double[][] matrice3) {
        double productOfPositives3 = 1;
        for(int i = 0; i < matrice3.length; i++)
        {
            for(int k = 0; k < matrice3[i].length; k++)
            {
                if(matrice3[i][k] > 0)
                productOfPositives3 *= matrice3[i][k];
            }
        }
        return productOfPositives3;
    }

    private static double getProductOfPositives2(double[][] matrice2) {
        double productOfPositives2 = 1;
        for(int i = 0; i < matrice2.length; i++)
        {
            for(int k = 0; k < matrice2[i].length; k++)
            {
                if(matrice2[i][k] > 0)
                productOfPositives2 *= matrice2[i][k];
            }
        }
        return productOfPositives2;
    }

    private static double getProductOfPositives1(double[][] matrice1) {
        double productOfPositives1 = 1;
        for(int i = 0; i < matrice1.length; i++)
        {
            for(int k = 0; k < matrice1[i].length; k++)
            {
                if(matrice1[i][k] > 0)
                productOfPositives1 *= matrice1[i][k];
            }
        }
        return productOfPositives1;
    }
}
