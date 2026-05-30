import java.util.Arrays;
import java.util.Scanner;

public class CyclicSort {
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
        cyclicSort(arr);
    }
    static void cyclicSort(int[] arr) {
       int n = arr.length;
       int i = 0;
       while(i < n) {
           int correctIndex = arr[i] - 1;
           if(arr[i] != arr[correctIndex]) {
               int temp = arr[i];
               arr[i] = arr[correctIndex];
               arr[correctIndex] = temp;
           } else {
               i++;
           }
       }
       System.out.println("After Sorting: " + Arrays.toString(arr));
    }
}
