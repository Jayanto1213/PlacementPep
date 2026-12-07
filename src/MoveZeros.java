public class MoveZeros {
    public static void main(String[] args) {
        int arr[]={1,3,0,3,2,0,4,0,0,0,4};
        int j=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]!=0){
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println("ALL th eZeros are in the last : ");
        for (int i =0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
