# Minimum Number of Refueling Stops

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

A car travels from a starting position to a destination which is `target` miles east of the starting position.

There are gas stations along the way. The gas stations are represented as an array `stations` where `stations[i] = [positioni, fueli]` indicates that the `ith` gas station is `positioni` miles east of the starting position and has `fueli` liters of gas.

The car starts with an infinite tank of gas, which initially has `startFuel` liters of fuel in it. It uses one liter of gas per one mile that it drives. When the car reaches a gas station, it may stop and refuel, transferring all the gas from the station into the car.

Return *the minimum number of refueling stops the car must make in order to reach its destination*. If it cannot reach the destination, return `-1`.

Note that if the car reaches a gas station with `0` fuel left, the car can still refuel there. If the car reaches the destination with `0` fuel left, it is still considered to have arrived.

 

Original
Java
 **Example 1:** 

```
Input: target = 1, startFuel = 1, stations = []
Output: 0
Explanation: We can reach the target without refueling.

```

 **Example 2:** 

```
Input: target = 100, startFuel = 1, stations = [[10,100]]
Output: -1
Explanation: We can not reach the target (or even the first gas station).

```

 **Example 3:** 

```
Input: target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
Output: 2
Explanation: We start with 10 liters of fuel.
We drive to position 10, expending 10 liters of fuel. We refuel from 0 liters to 60 liters of gas.
Then, we drive from position 10 to position 60 (expending 50 liters of fuel),
and refuel from 10 liters to 50 liters of gas. We then drive to and reach the target.
We made 2 refueling stops along the way, so we return 2.

```

 

 **Constraints:** 

- `1 <= target, startFuel <= 109`
- `0 <= stations.length <= 500`
- `1 <= positioni < positioni+1 < target`
- `1 <= fueli < 109`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 96.57%)  
**Memory:** 46.6 MB (beats 15.65%)  
**Submitted:** 2026-12-18T17:32:45.852Z  

```java
import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int n = stations.length;
        int stops = 0;
        int i = 0;
        long maxReach = startFuel;
        
        while (maxReach < target) {
            // Jo stations current reach me aa gaye hain, unka fuel heap me daalo
            while (i < n && stations[i][0] <= maxReach) {
                maxHeap.offer(stations[i][1]);
                i++;
            }
            
            // Agar heap khali hai, matlab aage nahi ja sakte
            if (maxHeap.isEmpty()) {
                return -1;
            }
            
            // Sabse zyada fuel wale station se refuel karo
            maxReach += maxHeap.poll();
            stops++;
        }
        
        return stops;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-number-of-refueling-stops/)