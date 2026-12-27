class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        List<Integer>[] posS = new ArrayList[26];
        List<Integer>[] posT = new ArrayList[26];
        for(int c = 0; c< 26; c++){
            posS[c] =  new ArrayList<>();
            posT[c] = new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            posS[s.charAt(i)-'a'].add(i);
             posT[t.charAt(i)-'a'].add(i);
        }
        long ans = 0;
        for (int c = 0;c < 26;c++){
            List<Integer>a = posS[c];
            List<Integer>b = posT[c];
            for(int k = 0;k<a.size();k++){
                ans += Math.abs((long)a.get(k)-b.get(k));
            }
        }
        return ans;
        
    }
}