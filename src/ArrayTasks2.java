import java.util.Arrays;

public class ArrayTasks2 {

//    Given an int array length 3, if there is 2 in the array immediately followed by a 3, change the element 3 to 0, and return the changed array.
//123---120
//        234---204
//        122---122

    int[] meth1(){
        int arr[]={2,2,3};
for (int i=0; i<=arr.length-2;i++){
    if (arr[i]==2 && arr[i+1]==3){
        arr[i+1]=0;
    }
}

        return arr;
    }

    int[] meth2(int arr[]){
        int sum=0;

        if (arr.length  >= 2) {
             sum=arr[0]+arr[1];
        }else {
            return new int[]{sum=0};
        }
        return new int[]{sum};
    }

//---------------------------------------------------------------------------------------------------------------------------------
//    Given an array of ints, return true if 6 appears as either the first or last element in the array. The array will be length 1 or more.
//
//    firstLast6([1, 2, 6]) ? true
//    firstLast6([6, 1, 2, 3]) ? true
//    firstLast6([13, 6, 1, 2, 3]) ? false
public boolean firstalast6(int nums[]){

        if (nums[0]==6 || nums[nums.length-1]==6){
            return true;

        }
        return false;

}
//--------------------------------------------------------------------------------------------------------------------------------------

//   Given 2 arrays of ints, a and b, return true if they have the same first element or they have the same last element. Both arrays will be length 1 or more.
//
//commonEnd([1, 2, 3], [7, 3]) ? true
//commonEnd([1, 2, 3], [7, 3, 2]) ? false
//commonEnd([1, 2, 3], [1, 3]) ? true
public  boolean commandEnd(int a[],int b[]){
        if(a[0]==b[0] || a[a.length-1]==b[b.length-1]){
            return true ;
        }
        return false;
}

//-----------------------------------------------------------------------------------------------------------------------------
//    Given an array of ints length 3, return an array with the elements "rotated left" so {1, 2, 3} yields {2, 3, 1}.
//
//
//    rotateLeft3([1, 2, 3]) ? [2, 3, 1]
//    rotateLeft3([5, 11, 9]) ? [11, 9, 5]
//    rotateLeft3([7, 0, 0]) ? [0, 0, 7]

public int[] rotateLeft(int nums[]){
        return new int[]{nums[1],nums[2],nums[0]};
}

//-----------------------------------------------------------------------------------------------------------------------------

//    Given an int array, return a new array with double the length where its last element is the same as the original array, and all the other elements are 0. The original array will be length 1 or more.
//
//
//    makeLast([4, 5, 6]) ? [0, 0, 0, 0, 0, 6]
//    makeLast([1, 2]) ? [0, 0, 0, 2]
//    makeLast([3]) ? [0, 3]
public  int[] makeLast(int nums[]){

        int doubl[]=new int[(nums.length)*2];
        int last=nums[nums.length-1];
         doubl[doubl.length-1]=last;
        return doubl;
}


//-----------------------------------------------------------------------------------------------------------------------------

//    Given an array of integers, return true if one of the first '4' elements in the array is "9".
//
//    Hint: The array length may be less than '4'.
//
//
//    arr{10,20,3,9,5000} ---> true
//    arr{10,20,3,85,5000} ---> false
//    arr{10,20,3,50,9} ---> false
    public int singleNumber(int[] nums) {
        int result = 0;
        for(int num : nums)
        {
            result ^= num;
        }
        return result;
    }

//bubble sort
    public boolean bubbbleSort(int[] n){
        System.out.println(Arrays.toString(n));
        for (int i=0;i<=n.length-1;i++){
          for (int j=0; j<n.length-1;j++){
              if (n[j]>n[j+1]){
int temp=n[j];
n[j]=n[j+1];
n[j+1]=temp;
              }
          }

        }
        System.out.println(Arrays.toString(n));

        return false;
    }
    static void main(String[] args) {
      ArrayTasks2 obj =new ArrayTasks2();
      int result[]=obj.meth1();
//      System.out.println(Arrays.toString(result));
//        int arr1[]={10,2,2};
//      int result1[]=obj.meth2(arr1);
//      System.out.println(Arrays.toString(result1));


//        int arr2[]={3,1,2,6};
//        boolean result2=obj.firstalast6(arr2);
//        System.out.println(result2);

        int arr2[]={1,2,3};
//        int arr3[]={2,2,3};
//
//        boolean result2=obj.commandEnd(arr2,arr3);
//        System.out.println(result2);

//        int[] result4=obj.rotateLeft(arr2);
//        System.out.println(Arrays.toString(result4));
//        int arr5[]={2};
//        int[] result5=obj.makeLast(arr5);
//        System.out.println(Arrays.toString(result5));

//        int arr6[]={2,2,1};
//        int result6=obj.singleNumber(arr6);
//        System.out.println(result6);



        int arr7[]={ 64, 34, 25, 12, 22, 11, 90};
        boolean result7=obj.bubbbleSort(arr7);
        System.out.println(result7);

    }
}
