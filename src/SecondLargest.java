public class SecondLargest {
    public static void main(String[] args) {
//        int arr[]={34,33,23,64,11,63,78,45};

        int arr[]={11,11,11,11,11,11,11};

        int largest =arr[0];
        int secondLargest=0;
        boolean found = false;

        for (int i =0;i<arr.length;i++){

            if (arr[i]>largest)
            {
                secondLargest=largest;
                largest=arr[i];
                found=true;

            }
            else if (arr[i]<largest && (!found|| arr[i]>secondLargest))
            {
                secondLargest=arr[i];
                found=true;
            }
        }
        System.out.println("largest element: "+largest);
        if (found)
        {
            System.out.println("secondLargest : "+secondLargest);

        }
        else{
            System.out.println("secondlargest not found all elements are duplicate.");
        }
    }
}
