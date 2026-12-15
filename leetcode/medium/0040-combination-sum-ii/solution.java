import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // Sort to group duplicates and allow early pruning
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remain, int start, List<Integer> path, List<List<Integer>> result) {
        if (remain == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Skip duplicate numbers at the same tree level
            if (i > start && candidates[i] == candidates[i - 1]) continue;

            // Stop early since array is sorted and remaining numbers are too big
            if (candidates[i] > remain) break;

            path.add(candidates[i]);
            // Pass (i + 1) because each number can only be used once
            backtrack(candidates, remain - candidates[i], i + 1, path, result);
            path.remove(path.size() - 1); // Backtrack
        }
    }
}
