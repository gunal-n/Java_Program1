// A party has been organised on cruise. 
// The party is organised for a limited time(T). The number of guests entering (E[i]) and leaving (L[i]) the party at every hour is represented as elements of the array. The task is to find the maximum number of guests present on the cruise at any given instance within T hours.
// Example 1:
// Input :
// 5    -> Value of T
// [7,0,5,1,3]  -> E[], Element of E[0] to E[N-1], where input each element is separated by new line 
// [1,2,1,3,4]   -> L[], Element of L[0] to L[N-1], while input each element is separate by new line.

import java.util.*;
public class game {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int t = sc.nextInt();

        int[] E = new int[t];
        for(int i = 0; i < t; i++){
            E[i] = sc.nextInt();
        }

        int[] L = new int[t];
        for(int i = 0; i < t; i++){
            L[i] = sc.nextInt();
        }

        int max = 0;
        int current = 0;
        for(int i = 0; i < t; i++){
            current += E[i] - L[i];
            //  max = Math.max(max, current);
            if(current > max){
                max = current;
            }
        }
        System.out.println(max);

        sc.close();
    }
}
