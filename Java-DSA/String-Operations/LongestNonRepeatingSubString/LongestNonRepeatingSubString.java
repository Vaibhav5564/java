// Solve 3 problems using Java: Valid Anagram, First Non-Repeating Character and Longest Substring Without Repeating Characters. Try to optimise your solutions and explain their time complexity.
import java.util.*;
class java{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("");
        System.out.println("Enter a String - ");
        String str = sc.nextLine();
        for(int i=0; i<str.length(); i++){
            int flg = 0;
            for(int j=0; j<str.length(); j++){
                if(i!=j && str.charAt(i) == str.charAt(j)){
                    flg = 1;
                    break;
                }
            }
            if(flg==0){
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }
}