
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Calculate frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Step 2: Create Min Heap
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // Step 3: Traverse the HashMap
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int element = entry.getKey();
            int freq = entry.getValue();

            // Current pair: {frequency, element}
            int[] curr = {freq, element};

            // If heap size is less than k
            if (pq.size() < k) {
                pq.add(curr);
                continue;
            }

            // If current frequency is smaller
            if (curr[0] < pq.peek()[0]) {
                continue;
            }

            // Remove minimum frequency element
            pq.poll();

            // Insert current element
            pq.add(curr);
        }

        // Step 4: Store result
        int[] res = new int[k];
        int index = 0;

        while (!pq.isEmpty()) {
            res[index] = pq.peek()[1];
            index++;
            pq.poll();
        }

        // Step 5: Return result
        return res;
    }
}
