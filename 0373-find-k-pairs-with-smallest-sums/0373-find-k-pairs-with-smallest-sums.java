
class Solution {

    class Pair {
        int idx1, idx2, sum;

        public Pair(int idx1, int idx2, int sum) {
            this.idx1 = idx1;
            this.idx2 = idx2;
            this.sum = sum;
        }
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {

        List<List<Integer>> result = new ArrayList<>();

        if (nums1.length == 0 || nums2.length == 0 || k == 0)
            return result;

        Set<String> visited = new HashSet<>();

        PriorityQueue<Pair> heap =
            new PriorityQueue<>((a, b) -> Integer.compare(a.sum, b.sum));

        heap.offer(new Pair(0, 0, nums1[0] + nums2[0]));
        visited.add("0,0");

        while (!heap.isEmpty() && result.size() < k) {

            Pair p = heap.poll();

            int i1 = p.idx1;
            int i2 = p.idx2;

            result.add(Arrays.asList(nums1[i1], nums2[i2]));

            // Move down
            int newI1 = i1 + 1;

            if (newI1 < nums1.length && !visited.contains(newI1 + "," + i2)) {

                heap.offer(new Pair(newI1, i2,
                    nums1[newI1] + nums2[i2]));

                visited.add(newI1 + "," + i2);
            }

            // Move right
            int newI2 = i2 + 1;

            if (newI2 < nums2.length && !visited.contains(i1 + "," + newI2)) {

                heap.offer(new Pair(i1, newI2,
                    nums1[i1] + nums2[newI2]));

                visited.add(i1 + "," + newI2);
            }
        }

        return result;
    }
}
