package DSA.Sorting;

class SelSort{
    public void sort(int arr[],int n){
        
        for(int i=0;i<n-1;i++){
            int min = i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        
        for(int el : arr){
            System.out.print(el + " ");
        }
    }
}

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = {4,1,3,9,7};
        int n = arr.length;

        SelSort s = new SelSort();

        s.sort(arr, n);
    }
}
