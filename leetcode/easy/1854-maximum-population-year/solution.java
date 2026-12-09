class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] years = new int[2051]; // 1950 se 2050 tak
        
        for (int[] log : logs) {
            years[log[0]]++; // Birth par +1
            years[log[1]]--; // Death par -1 (kyunki death wale saal me wo alive nahi hai)
        }
        
        int maxAlive = 0;
        int maxYear = 1950;
        int currentAlive = 0;
        
        for (int i = 1950; i <= 2050; i++) {
            currentAlive += years[i];
            if (currentAlive > maxAlive) {
                maxAlive = currentAlive;
                maxYear = i;
            }
        }
        return maxYear;
    }
}