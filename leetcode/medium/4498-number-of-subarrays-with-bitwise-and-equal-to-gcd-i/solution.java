import java.util.*;

class Solution {
    public long countSubarrays(int[] nums) {
        long ans = 0;

        // Each entry: {value, count}
        // Represents consecutive starting positions ending at current index
        List<int[]> prevAnd = new ArrayList<>();
        List<int[]> prevGcd = new ArrayList<>();

        for (int num : nums) {
            // Build AND segments for subarrays ending at current index
            List<int[]> curAnd = new ArrayList<>();
            curAnd.add(new int[]{num, 1});

            for (int[] p : prevAnd) {
                int val = p[0] & num;
                int cnt = p[1];

                if (curAnd.get(curAnd.size() - 1)[0] == val) {
                    curAnd.get(curAnd.size() - 1)[1] += cnt;
                } else {
                    curAnd.add(new int[]{val, cnt});
                }
            }

            // Build GCD segments for subarrays ending at current index
            List<int[]> curGcd = new ArrayList<>();
            curGcd.add(new int[]{num, 1});

            for (int[] p : prevGcd) {
                int val = gcd(p[0], num);
                int cnt = p[1];

                if (curGcd.get(curGcd.size() - 1)[0] == val) {
                    curGcd.get(curGcd.size() - 1)[1] += cnt;
                } else {
                    curGcd.add(new int[]{val, cnt});
                }
            }

            // Merge the two segment lists and count matching positions
            int i = 0, j = 0;
            int remAnd = curAnd.get(0)[1];
            int remGcd = curGcd.get(0)[1];

            while (i < curAnd.size() && j < curGcd.size()) {
                int take = Math.min(remAnd, remGcd);

                if (curAnd.get(i)[0] == curGcd.get(j)[0]) {
                    ans += take;
                }

                remAnd -= take;
                remGcd -= take;

                if (remAnd == 0) {
                    i++;
                    if (i < curAnd.size()) {
                        remAnd = curAnd.get(i)[1];
                    }
                }

                if (remGcd == 0) {
                    j++;
                    if (j < curGcd.size()) {
                        remGcd = curGcd.get(j)[1];
                    }
                }
            }

            prevAnd = curAnd;
            prevGcd = curGcd;
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}