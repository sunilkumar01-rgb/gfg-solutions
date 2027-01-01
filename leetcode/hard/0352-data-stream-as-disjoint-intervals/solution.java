import java.util.*;

class SummaryRanges {
    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        if (map.containsKey(value)) return;

        Integer l = map.floorKey(value);
        Integer h = map.ceilingKey(value);

        if (l != null && map.get(l) >= value) return;

        boolean mergeLeft = (l != null && map.get(l) + 1 == value);
        boolean mergeRight = (h != null && h - 1 == value);

        if (mergeLeft && mergeRight) {
            map.put(l, map.get(h));
            map.remove(h);
        } else if (mergeLeft) {
            map.put(l, value);
        } else if (mergeRight) {
            map.put(value, map.get(h));
            map.remove(h);
        } else {
            map.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[map.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            res[i][0] = e.getKey();
            res[i][1] = e.getValue();
            i++;
        }
        return res;
    }
}
