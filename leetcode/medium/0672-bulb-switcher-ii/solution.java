class Solution {
    public int flipLights(int n, int presses) {
        // No presses means the initial state is the only state
        if (presses == 0) {
            return 1;
        }
        
        // Only 1 bulb: can be ON or OFF
        if (n == 1) {
            return 2;
        }
        
        // 2 bulbs: 3 states for 1 press, all 4 states for 2 or more presses
        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }
        
        // 3 or more bulbs: caps at 8 maximum possible states
        if (presses == 1) {
            return 4;
        }
        if (presses == 2) {
            return 7;
        }
        return 8;
    }
}
