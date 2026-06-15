public class Average {
    public static <T extends Number> double average(T[] arr){
        double sum=0;
        for(int i=0;i<arr.length;i++){
            double value = Double.valueOf(arr[i]+"");
            sum+=value;
        }
        return sum/arr.length;
    }
    public static void printAverages(double avg){
        System.out.println("Trung bình các giá trị trong mảng: "+avg);
    }

    public static void main(String[] args) {
        Integer[] intArr = {5,10,15};
        printAverages(average(intArr));

        Double[] doubleArr = {5.0,10.0,15.0,23.4};
        printAverages(average(doubleArr));

    }
}
