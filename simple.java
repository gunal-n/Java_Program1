// import java.util.Arrays;
// import java.util.Scanner;

// public class simple {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String str = sc.nextLine();

//         StringBuilder str1 = new StringBuilder(str);
//         char[] ch = str1.toString().toCharArray();

//         Arrays.sort(ch);
//         System.out.println(new String(ch));

//         System.out.println("value of k");
//         int k = sc.nextInt();
        
//         if(k >= 1 && k <= ch.length){
//             System.out.println(ch[k]);
//         }
//         else{
//             System.out.println("Enter a k value");
//         }
//         sc.close();
//     }
// }



import java.util.Arrays;
import java.util.Scanner;

public class simple {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        // System.out.println(Arrays.toString(arr));

        System.out.println("value of k");
        int k = sc.nextInt();
        
        if(k >= 0 && k < arr.length){
            System.out.println(arr[k]);
        }
        sc.close();
    }
}
