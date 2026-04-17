import java.util.Arrays;

public class ArrayTasks {

  String[] meth1(int arr1[], char arr2[]) {
    int nums[] = new int[arr1.length];
    int count = 0;
    for (int i = arr1.length - 1; i >= 0; i--) {
      nums[count++] = arr1[i];
    }
    System.out.println(Arrays.toString(arr1));

    System.out.println(Arrays.toString(nums));


for (int i=0;i<=arr2.length-1;i++)
  System.out.print(arr2[i]+" ");
System.out.println();
    for (int i=arr2.length-1;i>=0;i--)
      System.out.print(arr2[i]+" ");
    System.out.println();
for(char data:arr2)
  System.out.print(data+" ");


     return new String[] {"india","china","USA","japan"};
  }

    static void main(String[] args) {
      int arr1[]={1,2,3,4,5};
              char arr2[]={'a','b','c','d'};

        String result[]=new ArrayTasks().meth1(arr1,arr2);
        if (result.length%2==0){
          System.out.println(result[0]);
        }
    }
}
