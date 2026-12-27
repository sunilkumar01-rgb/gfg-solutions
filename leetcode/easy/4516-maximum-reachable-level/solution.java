class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int level = x;
        while (level < 100){
            int cost = (level <70)?
                fastRate : slowRate;
            if(t < cost){
                break;
            }
            t -= cost;
            level++;
        }
        return level;
        
    }
}