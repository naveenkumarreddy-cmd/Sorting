import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {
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
        insertionSort(arr);

    }

    static void insertionSort(int[]arr) {
        int n = arr.length;

        for(int i=0;i<n-1;i++) {
            for(int j=i+1;j>0;j--) {
                if(arr[j-1] > arr[j]) {
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                } else break;
            }
        }
        System.out.println("After Sorting: " + Arrays.toString(arr));
    }
}
