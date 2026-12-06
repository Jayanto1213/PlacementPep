public class minMax {
    public static void main(String[] args) {
        int arr[]={12,34,11,56,34};

        int min= arr[0];
        int max = arr[0];

        for (int i=0;i<arr.length;i++){
            if (arr[i]>max){
                max= arr[i];
            }
            if (arr[i]<min){
                min = arr[i];
            }
        }

        System.out.println("min : "+min);
        System.out.println("max : "+max);


//        System.out.println("enter the size of array : ");
//        int n =sc.nextInt();
//        int arr[]= new int[n];
//        int sum =0;
//
//        System.out.println("enter the element : ");
//        for (int i=0;i<arr.length;i++){
//            arr[i]=sc.nextInt();
//            sum=sum+arr[i];
//
//        }
//        double avg = (double) sum/n;
//        System.out.println("sum: "+sum);
//        System.out.println("avg : "+avg);
    }
}
