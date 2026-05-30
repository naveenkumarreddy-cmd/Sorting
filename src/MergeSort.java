import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
    int[] arr ={0,1,4,2};
    System.out.println("Array before Sorting");
    System.out.println(Arrays.toString(arr));
    System.out.println("After Merge Sort");
    System.out.println(Arrays.toString(sort(arr)));


    }

static int[] sort(int[] arr) {
    if(arr.length == 1) return arr;
    int mid = arr.length/2;

    int[] left = sort(Arrays.copyOfRange(arr,0,mid));
    int[] right = sort(Arrays.copyOfRange(arr,mid,arr.length));
    return merge(left,right);
}
static int[] merge(int[] left,int[] right) {
    int i = 0;
    int j = 0;
    int k = 0;
    int[] ans = new int[left.length+right.length];

    while(i<left.length && j<right.length) {
        if (left[i] <= right[j]) {
            ans[k] = left[i];
            i++;
            k++;
        } else {
            ans[k] = right[j];
            j++;
            k++;
        }
    }
    while(i<left.length) {
        ans[k] = left[i];
        i++;
        k++;
    }
    while(j<right.length) {
        ans[k] = right[j];
        j++;
        k++;
    }
    return ans;
}
}

