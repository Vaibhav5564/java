import java.util.*;

public class InsertionSort {

    int[] iSort(int[] arr) {
        for(int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while(j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InsertionSort in = new InsertionSort();

        System.out.println("Enter Total No. of Elements in Array - ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            System.out.println("Enter No.- ");
            arr[i] = sc.nextInt();
        }

        int[] result = in.iSort(arr);

        System.out.println("Sorted Array:");

        for(int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}