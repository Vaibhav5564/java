import java.util.*;

public class SelectionSort {

    int[] sSort(int[] arr) {
        for(int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[j] < arr[i]) min = j;
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SelectionSort s = new SelectionSort();

        System.out.println("Enter Total No. of Elements in Array - ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            System.out.println("Enter No.- ");
            arr[i] = sc.nextInt();
        }

        int[] result = s.sSort(arr);

        System.out.println("Sorted Array:");

        for(int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}