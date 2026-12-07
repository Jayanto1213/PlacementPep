public class bubbleSort {
    public static void main(String[] args) {
        int arr[]= {12,45,3,2,45,5,12,43,5};

        for (int i=arr.length-1;i>=0;i--){
            for (int j=0;j<=i-1;j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]= temp;
                }
            }
        }

        // logic of removing duplicate
        int j= 0;
        for (int i =1;i<arr.length;i++){
            if (arr[i]!=arr[j]){
                j++;
                arr[j]= arr[i];

            }
        }
        // count the duplicate element

        int uniquecount= j+1;
        int duplicate = arr.length-uniquecount;
        System.out.println("Unique elements: " + uniquecount);
        System.out.println("Duplicate occurrences: " + duplicate);
        System.out.println("Sorted array: ");
        for (int i=0;i<=j;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
