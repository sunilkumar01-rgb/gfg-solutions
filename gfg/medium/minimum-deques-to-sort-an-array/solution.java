import java.util.Arrays;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];

        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Value ke basis par sort karein
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        // dir = -1 (decreasing index trend / front insertion), dir = 1 (increasing index trend / back insertion)
        int dir = -1; 

        for (int i = 1; i < n; i++) {
            if (dir == -1) {
                if (pairs[i][1] > pairs[i - 1][1]) {
                    dir = 1; // Ab back mein insert ho raha hai
                }
            } else {
                if (pairs[i][1] < pairs[i - 1][1]) {
                    deques++; // Naya deque start karna padega
                    dir = -1;
                }
            }
        }

        return deques;
    }
}
