import java.util.*;
public class mints {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int len = sc.nextInt();
            int[] mints = new int[len];
            mints[0] = n;
            int prefixSum = mints[0];
            int total = mints[0];
            for (int i = 1; i < len; i++) {
                mints[i] = prefixSum - 1;
                prefixSum += mints[i];
                total += mints[i];
            }
            System.out.println(total);
        }
    }
