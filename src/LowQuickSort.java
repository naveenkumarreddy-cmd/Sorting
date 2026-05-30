import java.util.Arrays;

public class LowQuickSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        System.out.println("Before Sorting \n " + Arrays.toString(arr));
        System.out.println("After Sorting by Quick sort");
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    static void sort(int[] arr,int low,int high)  {
        if(low < high) {
            int pivot = partition(arr,low,high);
            sort(arr,low,pivot-1);
            sort(arr,pivot+1,high);
        }
    }

    static int partition (int[] arr,int low,int high) {
        int pivot = arr[low];
        int i = low + 1;
        int j = high;

        while(i <= j) {
            while( i <= high && arr[i] <= pivot) {
                i++;
            }
            while(arr[j] > pivot) {
                j--;
            }

            if(i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

        }
        // Use arr[low] if we use pivot array elements not changes....in this swaping...
        int temp = arr[low];
        arr[low]= arr[j];
        arr[j] = temp;
        return j;
    }
}
