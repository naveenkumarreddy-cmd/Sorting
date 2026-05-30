import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of array");
         for(int i=0;i<n;i++) {
             arr[i] = sc.nextInt();
         }

         System.out.println("Before Sorting : " + Arrays.toString(arr));
          bubbleSort(arr);
    }

    static void  bubbleSort(int[] arr) {
        int n = arr.length;
        for(int i=0;i<n-1;i++) {
            boolean swapped = false;
            for(int j=1;j<n-i;j++) {
                if(arr[j-1] > arr[j]) {
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                    swapped = true;
                }
            }
            if(!swapped) break;
         }
        System.out.println("After Sorting: "+ Arrays.toString((arr)));
    }
}
