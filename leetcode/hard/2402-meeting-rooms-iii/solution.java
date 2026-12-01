import java.util.*;

class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        
        int[] count = new int[n];
        PriorityQueue<Integer> available = new PriorityQueue<>();
        for (int i = 0; i < n; i++) available.add(i);
        
        // {end_time, room_index}
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> 
            a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1])
        );
        
        for (int[] meeting : meetings) {
            long start = meeting[0], end = meeting[1];
            
            // Free rooms jinki meeting khatam ho gayi
            while (!busy.isEmpty() && busy.peek()[0] <= start) {
                available.add((int) busy.poll()[1]);
            }
            
            if (!available.isEmpty()) {
                int room = available.poll();
                count[room]++;
                busy.add(new long[]{end, room});
            } else {
                long[] earliest = busy.poll();
                count[(int) earliest[1]]++;
                busy.add(new long[]{earliest[0] + (end - start), earliest[1]});
            }
        }
        
        int maxRoom = 0;
        for (int i = 1; i < n; i++) {
            if (count[i] > count[maxRoom]) maxRoom = i;
        }
        return maxRoom;
    }
}