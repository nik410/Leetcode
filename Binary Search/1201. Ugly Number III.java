// Task: An ugly number is a positive integer that is divisible by a, b, or c.
//       Given four integers n, a, b, and c, return the nth ugly number.

// Constraint: 1 <= n, a, b, c <= 10^9
//             1 <= a * b * c <= 10^18
//             It is guaranteed that the result will be in range [1, 2 * 10^9].

// Approach: Beautiful problem which spans in both binary search and a good maths concept or trick.
//           Binary Search thought process is due to the nature of n increasing across the lower and upper bound.

// Time and Space Complexity: 
//   TC: O(log (1e18))
//   SC: O(1)

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int maxEle = Math.max(a, Math.max(b, c));
        int minEle = Math.min(a, Math.min(b, c));

        long l = minEle, r = (long)(1e18);

        while(l <= r){
            long mid = l + (r - l) / 2;

            long totalUglyNumbers =  mid / a + mid / b + mid / c
                                    - mid / lcm(a, b)
                                    - mid / lcm(b, c)
                                    - mid / lcm(a, c)
                                    + mid / lcm(lcm(a, b), c);
            if(totalUglyNumbers >= n){
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }
        };

        // System.out.println("l: " + l + " r: " + r);

        return (int)l;

    }

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}
