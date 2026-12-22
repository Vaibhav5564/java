import java.util.*;

public class BubbleSort {

    int[] bSort(int[] arr) {
        for(int i = 0; i < arr.length - 1; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[j] < arr[i]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BubbleSort b = new BubbleSort();

        System.out.println("Enter Total No. of Elements in Array - ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            System.out.println("Enter No.- ");
            arr[i] = sc.nextInt();
        }

        int[] result = b.bSort(arr);

        System.out.println("Sorted Array:");

        for(int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}