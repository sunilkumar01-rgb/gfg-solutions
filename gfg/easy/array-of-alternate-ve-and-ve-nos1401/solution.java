import java.util.ArrayList;
import java.util.List;

class Solution {
    void rearrange(int[] arr) {
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        // 1. Positive (0 ke saath) aur Negative numbers ko alag-alag lists mein store karein
        for (int num : arr) {
            if (num >= 0) {
                pos.add(num);
            } else {
                neg.add(num);
            }
        }

        int i = 0; // pos list ka pointer
        int j = 0; // neg list ka pointer
        int k = 0; // original array ka pointer

        // 2. Alternate order mein elements ko original array mein wapas daalein
        while (i < pos.size() && j < neg.size()) {
            arr[k++] = pos.get(i++);
            arr[k++] = neg.get(j++);
        }

        // 3. Agar positive elements bache hain, toh unhe as-is copy karein
        while (i < pos.size()) {
            arr[k++] = pos.get(i++);
        }

        // 4. Agar negative elements bache hain, toh unhe as-is copy karein
        while (j < neg.size()) {
            arr[k++] = neg.get(j++);
        }
    }
}
