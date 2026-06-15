import java.util.Arrays;
import java.util.Random;

public class Matrix {
    int[][] matrixA,matrixB;
    int n;
    public Matrix(int n){
        this.n=n;
        matrixA = new int[n][n];
        matrixB=new int[n][n];
        initValue();
    }

    public void initValue(){
        Random r = new Random();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
            matrixA[i][j]=r.nextInt(10);
            matrixB[i][j] = r.nextInt(10);
            }
        }
    }
    public void printMatrix(int[][] matrix){
        System.out.println("Matrix:===========");
        for (int[] rows : matrix) {
            for (int cols :rows) {
                System.out.printf("%d ", cols);
            }
            System.out.println();
        }
        System.out.println("=============");
    }
    public void printMatrixA(){
        printMatrix(matrixA);
    }
    public void printMatrixB(){
        printMatrix(matrixB);
    }
    public void sum2Matrix(){
        System.out.println("Tổng của hai ma trận: ========");
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.printf("%4d ",matrixA[i][j]+matrixB[i][j]);
        }
        System.out.println();
    }
        System.out.println("=============");
    }
    public void cross2Matrix(){
        System.out.println("Tích của 2 ma trận: ==========");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int sum=0;
                for(int k=0;k<n;k++){
                    sum+=matrixA[i][k]*matrixB[k][j];
                }
                System.out.printf("%5d ",sum);
            }
            System.out.println();
        }
        System.out.println("===========");
    }


    public static void main(String[] args) {
    Matrix m=new Matrix(2);
    m.printMatrixA();
    m.printMatrixB();
    m.sum2Matrix();
    m.cross2Matrix();
    }
}
