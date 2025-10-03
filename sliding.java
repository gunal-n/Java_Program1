import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class sliding{
    // public static void main(String args[]){
    //     Scanner s = new Scanner(System.in);
    //     int n = s.nextInt();

    //     int[] arr = new int[n];
    //     for(int i = 0; i < n; i++){
    //         arr[i] = s.nextInt();
    //     }

    //     System.out.println("K value");
    //     int k = s.nextInt();

    //     int first = 0;
    //     for(int i = 0; i < k; i++){
    //         first += arr[i];
    //     }

    //     int max = first;
    //     for(int i = k; i < n; i++){
    //         first += arr[i] - arr[k - 1];
    //         max = Math.max(first, max);
    //     }

    //     System.out.println(max);
    //     s.close();
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);

    //     int n = sc.nextInt();

    //     if(findprime(n)){
    //         System.out.println("Is a prime");
    //     }
    //     else{
    //         System.out.println("Not a prime");
    //     }
    //     sc.close();
    // }
    // public static boolean findprime(int n){
    //     if(n <= 0){
    //         return false;
    //     }
    //     for(int i = 2; i <= Math.sqrt(n); i++){
    //         if(n % i == 0){
    //             return false;
    //         }
    //     }
    //         return true;
    // }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        Set<Character> set = new HashSet<>();
        int left = 0, maxlen = 0;

        for(int right = 0; right < str.length(); right++){
            while (set.contains(str.charAt(right))) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
            maxlen = Math.max(maxlen, right - left + 1);
        }
        System.out.println(maxlen);
        sc.close();
    }
}