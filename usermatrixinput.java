import java.util.Scanner;
class UserMatrixInput{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int rows=sc.nextInt();
        int cols=sc.nextInt();

        int[][] mat1 = new int[rows][cols];
        int[][] mat2 = new int[rows][cols];
        int[][] res = new int[rows][cols];


        






        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                res[i][j]=mat1[i][j] + mat2[i][j];
            }
        }

    }
}