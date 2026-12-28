
class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {

        int k = nums.size();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < k; i++) {

            pq.add(new int[]{nums.get(i).get(0), i, 0});

            max = Math.max(max, nums.get(i).get(0));
        }

        int[] resR = new int[2];

        int bestRange = Integer.MAX_VALUE;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int min = curr[0];
            int listIdx = curr[1];
            int idx = curr[2];

            if (max - min < bestRange) {

                bestRange = max - min;

                resR[0] = min;
                resR[1] = max;
            }

            if (idx + 1 < nums.get(listIdx).size()) {

                int next = nums.get(listIdx).get(idx + 1);

                pq.add(new int[]{next, listIdx, idx + 1});

                max = Math.max(max, next);

            } else {
                break;
            }
        }

        return resR;
    }
}
