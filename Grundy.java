import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.HashMap;

public class Grundy {

  private static HashMap<Integer, Integer> memo = new HashMap<>();

  private static int mex(Set<Integer> g) {
    int x = 0;
    while (g.contains(x)) {
        x++;
    }
    return x;
  }

  private static int grundy(int n) {
    if (n <= 1) {
        return 0;
    }
    if (memo.containsKey(n)) {
        return memo.get(n);
    }

    Set<Integer> g = new HashSet<>();
    int loop = (n - 2)/2 + 1;
    for (int i = 0; i < loop ; i++) {
        g.add(grundy(i) ^ grundy(n - i - 2));
    }

    int result = mex(g);
    memo.put(n, result);
    return result;
  }
    
  public static void main(String[] args) {
        System.out.println("Please provide the number of stones on stdin (e.g. \"5\").");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int g = grundy(n);
        System.out.println(g);
    }
}
