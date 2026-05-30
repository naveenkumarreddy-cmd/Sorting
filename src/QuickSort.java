import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
       int[] arr = {5,4,3,2,1};
       System.out.println("Before Sorting \n " + Arrays.toString(arr));
        System.out.println("After Sorting by Quick sort");
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void sort(int[] arr,int low,int high) {
        if(low >= high) return;

        int i = low;
        int j = high;
        int mid = (low + high) /2 ;
        int pivot = arr[mid];

        while(i <= j) {

            while(arr[i] < pivot) {
                i++;
            }
            while(arr[j] > pivot) {
                j--;
            }
            if(i<=j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        sort(arr,low,j);
        sort(arr,i,high);
    }
}
