package DSA.Sorting;

class Sort{
    public void bubble(int arr[],int n){
        for(int i=n-1;i>=0;i--){
            int didSwap = 0;
            for(int j=0;j<i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = 1;
                }
            }
            if(didSwap == 0) break;
        }

        for(int el : arr){
            System.out.print(el + " ");
        }
    }
}

public class BubbleSort {
    public static void main(String[] args) {
        int arr[] = {4,1,3,9,7};
        int n = arr.length;
        Sort s = new Sort();

        s.bubble(arr, n);

    }
}
