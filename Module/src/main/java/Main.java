//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
public class Main {


    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(arr, low, high);

        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }

    public static void merge(int[] left, int right[], int[] arr){
        int i=0;
        int a=0;
        int b=0;
        while(a< right.length && i< left.length){
            if(left[i]<=right[a]){
                arr[b]=left[i];
                i++;

            }
            else{
                arr[b]=right[a];
                a++;
            }
            b++;


        }
        while (i< left.length){
            arr[b]=left[i];
            i++;
            b++;
        }
        while(a< right.length){
            arr[b]=right[a];
            a++;
            b++;

        }


    }


    public static void mergeSort(int[] arr){
        if(arr.length<=1){
            return;
        }

        int mid=arr.length/2;
        int[] left= new int[mid];
        int[] right= new int[arr.length-mid];

        for (int i=0;i<mid;i++){
            left[i]=arr[i];

        }
        for(int i=mid; i<arr.length; i++){
            right[i-mid]=arr[i];
        }

        mergeSort(left);
        mergeSort(right);

        merge(left,right,arr);



    }
}
