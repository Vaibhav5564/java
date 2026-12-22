
import java.util.*;

class BinarySearch {

    boolean bSearch(int[] arr, int target, int low, int high) {

        // Base case
        if(low > high) return false;

        int mid = low + (high - low) / 2;

        if(arr[mid] == target) return true;

        if(arr[mid] < target)
            return bSearch(arr, target, mid + 1, high);

        else
            return bSearch(arr, target, low, mid - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BinarySearch b = new BinarySearch();

        int n, target;

        System.out.println("Enter Total No. of Elements in Array - ");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements in sorted order:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Target - ");
        target = sc.nextInt();

        if(b.bSearch(arr, target, 0, n - 1))
            System.out.println("Target is present in array");
        else
            System.out.println("Target is not present in array");

        sc.close();
    }
}
