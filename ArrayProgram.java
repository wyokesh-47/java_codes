import java.util.*;

public class ArrayProgram {
    public static void main(String[] str){

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int arr[] = new int[a];

        for(int i = 0; i < a; i++){
            arr[i] = sc.nextInt();
            arr[i] = arr[i]*10;
        }

        System.out.print(Arrays.toString(arr));
        sc.close();

    }
}
