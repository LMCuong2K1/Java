import java.util.Random;
import java.util.Scanner;

public class BaiTapVeMang {
    //Khai báo mảng số nguyên
    float a[];
    int n;
    public BaiTapVeMang(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào số lượng phần tử của mảng: ");
        n = sc.nextInt();
        a=createFloatArray(n);
    }
    private float[] createFloatArray(int n){
        float[] randomArr = new float[n];
        Random r = new Random();
        for (int i=0;i<n;i++){
            randomArr[i]= r.nextFloat();
        }
        return randomArr;
    }
    public void displayArr(){
        for (int i=0;i<a.length;i++){
            System.out.println("Phần tử thứ "+(i+1)+" là: "+ a[i]);
        }
    }
    //thêm một phần tử x vào cuối mảng
    public void addX(float x){
        float[] newArr = new float[n+1];
        for (int i=0;i<newArr.length-1;i++){
            newArr[i]=a[i];
        }
        newArr[newArr.length-1]=x;
        n+=1;
        a= newArr;
    }
    public void print2FirstElementsInArray(){
        double s=0;
        for(int i=0;i<=1&&i<a.length;i++){
            s+=a[i];
        }
        System.out.println("Tổng 2 phần tử đầu tiên trong mảng: "+s);
    }

    public void printSumAllElementsInArray(){
        double s=0;
        for(int i=0;i<n;i++){
            s+=a[i];
        }
        System.out.println("Tổng toàn bộ phần tử trong mảng: "+s);
    }

    public void searchSmallestElementInArray(){
        float min=a[0];
        for(int i=1;i<n;i++){
            if(a[i]<min){
                min=a[i];
            }
        }
        System.out.println("Giá trị nhỏ nhất trong mảng: "+min);
    }

    public void printRandomElementInArray(){
        Random r = new Random();
        System.out.println("Phần tử ngẫu nhiên trong mảng: "+a[r.nextInt(n)]);
    }

    public static void main(String[] args) {
        BaiTapVeMang baiTapVeMang = new BaiTapVeMang();
        baiTapVeMang.displayArr();
        baiTapVeMang.addX(10);
        baiTapVeMang.displayArr();
        baiTapVeMang.print2FirstElementsInArray();
        baiTapVeMang.printSumAllElementsInArray();
        baiTapVeMang.searchSmallestElementInArray();
        baiTapVeMang.printRandomElementInArray();

        //Array init
        float[] array = {3.5f,5.5f,4.52f,5.6f};
    }
}
