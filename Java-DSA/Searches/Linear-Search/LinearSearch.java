import java.util.*;

class LinearSearch {
    boolean lSearch(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == target) return true;
        }
        return false;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinearSearch l = new LinearSearch();

        int n, target;

        System.out.println("Enter Total No. of Elements in Array - ");
        n = sc.nextInt();
        
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            System.out.println("Enter No.- ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Target - ");
        target = sc.nextInt();

        if(l.lSearch(arr, target)) System.out.println("Target is present in array");
        else System.out.println("Target is not present in array");
    }
}