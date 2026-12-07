public class Sorting {
    public static void main(String[] args) {
        int arr[]= {10,40,23,45,34,19};
        boolean sorted= true;

        for (int i=0;i<arr.length-1;i++)
        {
            if (arr[i]>arr[i+1]){
                sorted= false;
                break;
            }
        }
        if (sorted)
        {
            System.out.println("sorted");
        }
        else {
            System.out.println("not Sorted");
        }
    }
}
