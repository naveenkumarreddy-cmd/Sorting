import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {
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
        selectionsort(arr);

    }

    static void selectionsort(int[] arr) {
        int n = arr.length;
        for(int i=0;i<n;i++) {
            int last = n-i-1;
            int maxIndex = getmaxIndex(arr,0,last);
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[last];
            arr[last] = temp;
        }
        System.out.println("After Sorting: " + Arrays.toString(arr));
    }

   static  int getmaxIndex(int[] arr,int first,int last) {
         int maxi = 0;
        for(int i=1;i<=last;i++) {
            if(arr[i] > arr[maxi]) maxi = i;
        }
        return maxi;
    }
}
