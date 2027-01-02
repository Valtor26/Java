package DSA.Sorting;

class Sort{
    public void quickSort(int arr[], int low, int high){
        if(low < high){
            int pIndex = partition(arr,low,high);

            quickSort(arr, low, pIndex-1);
            quickSort(arr, pIndex+1, high);
        }
    }

    public int partition(int arr[],int low, int high){
        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i < j){
            while(arr[i] <= pivot && i < high){
                i++;
            }
            while(arr[j] > pivot && j > low){
                j--;
            }

            if(i < j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    public int[] qs(int arr[]){
        quickSort(arr, 0, arr.length-1);

        return arr;
    }
}

public class QuickSortAlgo {
    public static void main(String[] args) {
        int arr[] = {4,1,3,9,7};

        Sort s = new Sort();

        int ans[] = s.qs(arr);

        for(int el : ans){
            System.out.print(el + " ");
        }
    }
}
