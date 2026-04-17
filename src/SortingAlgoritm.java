import java.sql.Array;
import java.util.Arrays;

public class SortingAlgoritm {
public int[] bubbleSort(int arr[]){

    for (int i = 0; i < arr.length-1 ; i++) {
        for (int j = 0; j < arr.length-1; j++) {
            if (arr[j]>arr[j+1]){
                int temp= arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
    System.out.println(Arrays.toString(arr));
    return arr;
}
public  int[] selectSort(int arr[]){
    for (int i = 0; i <= arr.length - 1; i++) {
        int minIndex = i;

        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }

            System.out.println(j);

        }

        // swap once
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;

        System.out.println("--------------------");
        System.out.println(Arrays.toString(arr));
        System.out.println("--------------------");
    }

    return arr;
}
    public int removeDuplicates(int[] nums) {
        int max = nums[nums.length-1];
        for(int i=0; i<nums.length; i++){
            int num = nums[i];
            for(int j=i+1; j<nums.length; j++){
                if(nums[j] >= 0 && nums[j] == num){
                    nums[j] = max+1;
                }
            }
        }

        for (int i = 0; i <= nums.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < nums.length; j++) {
                if ( nums[j] < nums[minIndex]) {
                    minIndex = j;
                }


            }

            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;

        }
        System.out.println(Arrays.toString(nums));
        int unique = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] <= max){
                unique++;
            }
        }
        System.out.println(unique);
        return unique;
    }



    public static void main(String[] args) {
  SortingAlgoritm sobj =new SortingAlgoritm();
  int arr[]={1,2,3};
  sobj.removeDuplicates(arr);
    }
}
