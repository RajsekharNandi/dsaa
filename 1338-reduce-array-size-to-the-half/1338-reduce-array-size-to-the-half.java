import java.util.*;

class Solution {
    public int minSetSize(int[] arr) {
        int n = arr.length;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.merge(x, 1, Integer::sum);
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts, Collections.reverseOrder());

        int removed = 0, setSize = 0;
        for (int c : counts) {
            removed += c;
            setSize++;
            if (removed * 2 >= n) break;
        }
        return setSize;
    }
}