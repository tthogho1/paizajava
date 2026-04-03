import java.util.Scanner;

public class Xor {
  
    private static long calculateXor(long a, long b) {
      return a ^ b;
    }
                
    public static void main(String[] args) {
      System.out.println("Please provide the number of integers followed by the integers themselves on stdin (e.g. \"5 3\").");
      Scanner sc = new Scanner(System.in);
      String nString = sc.nextLine();
      int n = Integer.parseInt(nString.trim());

      long[] a = new long[n];
      for (int i = 0; i < n; i++) {
        a[i] = sc.nextLong();
        // System.out.println(a[i]);
      }
      sc.close();
      
      long x = a[0];
      for (int i = 1; i < n; i++) {
        x = calculateXor(x, a[i]); 
      }
      System.out.println(x);
    }
}
