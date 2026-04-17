import java.sql.Array;
import java.util.Arrays;
import java.util.Scanner;

public class MyRegex {

    Scanner sc=new Scanner(System.in);
//incomplete or logic is not correct
    boolean meth1(String pattern){
        System.out.println(pattern);

        String[] result= pattern.split("\\.");
        for (int i = 0; i < result.length-1; i++) {
            String arr[]= new String[]{result[i]};
            System.out.println(arr.length);
            if (arr.length > 3) {

                return false;
            }

        }
        System.out.println(Arrays.toString(result));
        return true;
    }

    public static void main(String[] args) {
        System.out.println(new MyRegex().meth1("000.1234.12.034"));
    }
}
