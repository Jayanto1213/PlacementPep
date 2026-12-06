import java.util.Scanner;

public class ReveseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int  arr[]={34,56,79,34,23};

        int start = 0;
        int end =arr.length-1;
        int originial[]= arr.clone();

        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start ++;
            end--;
        }
        System.out.println("original elemtents :");
        for (int i=0;i<arr.length;i++)
        {
            System.out.print(originial[i]+" ");
        }
        System.out.println();
        System.out.println("reverse elements : ");
        for (int i=0;i<arr.length;i++){

            System.out.print(arr[i]+" ");
        }

    }
}
