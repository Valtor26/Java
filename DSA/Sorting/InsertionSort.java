package DSA.Sorting;

class Sort{
    public void insertSort(int arr[], int n){
        for(int i=0;i<n;i++){
            int j=i;

            while(j > 0 && arr[j-1] > arr[j]){
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;

                j--;
            }
        }

        for(int el : arr){
            System.out.print(el + " ");
        }
    }
}

public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = {4,1,3,9,7};
        int n = arr.length;

        Sort s = new Sort();

        s.insertSort(arr, n);
    }
}
