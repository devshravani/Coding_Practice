public class RotateLeft {
    public static void main(String[] args)
    {
        int arr[] = {10,20,30,40,50};
        int first = arr[0];
        //left rotation 
        for(int i=0;i< arr.length-1;i++)
        {
            arr[i] = arr[i+1];
        }
        arr[arr.length-1] = first;
        //print rotated array
        System.out.println("Left rotated array: ");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+ " ");
        }


    }
}
