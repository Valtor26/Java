package DSA.Sorting;
import java.util.*;
class Sort{
    public void merge(int arr[],int low, int mid, int high){
        List<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;

        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp.add(arr[left]);
                left+=1;
            }
            else{
                temp.add(arr[right]);
                right+=1;
            }
        }

        while(left <= mid){
            temp.add(arr[left]);
            left+=1;
        }

        while(right <= high){
            temp.add(arr[right]);
            right += 1;
        }

        for(int i=low;i<=high;i++){
            arr[i] = temp.get(i-low);
        }
    }

    public void mergeSt(int[] arr,int low, int high){
        if(low >= high) return;

        int mid = ((low + high)/2);

        mergeSt(arr,low,mid);
        mergeSt(arr,mid+1,high);
        merge(arr,low,mid,high);
    }

    public int[] mS(int[] arr){
        mergeSt(arr, 0, arr.length-1);

        return arr;
    }
}

public class MergeSort {
    public static void main(String[] args) {
        int arr[] = {4,1,3,9,7};

        Sort s = new Sort();

        int[] ans = s.mS(arr);

        for(int el : ans){
            System.out.print(el + " ");
        }
    }
}