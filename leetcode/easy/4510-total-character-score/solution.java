class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] maxLimit = new int[26];
        for(int i = 0;i< chars.length();i++){
            maxLimit[chars.charAt(i)-'a']=limits[i];
        }
        int totalScore = 0;
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i)-'a';
            if(maxLimit[idx]>0){
                totalScore++;
                maxLimit[idx]--;
            }
        }
        return totalScore;
        
    }
}