public class MissingNo {
    public static void main(String[] args) {
        int arr[] = {1,2,4,5};
        int n=5;
        int sum = n*(n+1)/2;
        int arrsum = 0;

        // calculte sum of natural no formula  =  n*(n+1)/2
       // This approach works when:
      // - Numbers start from 1.
     // - Numbers are consecutive.
    // - Only one number is missing.
   // - There are no duplicate numbers.
   for(int i=0; i<arr.length; i++)
   {
    arrsum += arr[i];
   }
   int missing = sum - arrsum;

   System.out.println("Missing number from the array is : "+missing);
    
    }
}
