class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> output = new ArrayList<>();
        output.add(intervals[0]);

        for (int[] interval: intervals) {
            int start = interval[0];
            int end = interval[1];
            int prevEnd = output.get(output.size() - 1)[1];

            if (start <= prevEnd) {
                output.get(output.size() - 1)[1] = Math.max(prevEnd, end);
            } else {
                int[] pair = new int[2];
                pair[0] = start;
                pair[1] = end;
                output.add(pair);
            }
        }
        return output.toArray(new int[output.size()][]);
    }
}
