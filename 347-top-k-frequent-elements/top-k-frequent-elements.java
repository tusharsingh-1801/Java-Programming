class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int n = nums.length;

        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        ArrayList<Integer>[] bucket = new ArrayList[n + 1];

        for(int i = 0; i <= n; i++) {
            bucket[i] = new ArrayList<>();
        }

        for(Map.Entry<Integer, Integer> it : mp.entrySet()) {
            int element = it.getKey();
            int freq = it.getValue();

            bucket[freq].add(element);
        }

        int[] result = new int[k];
        int index = 0;

        for(int i = n; i >= 1 && index < k; i--) {
            for(int element : bucket[i]) {
                result[index++] = element;

                if(index == k) {
                    break;
                }
            }
        }

        return result;
    }
}