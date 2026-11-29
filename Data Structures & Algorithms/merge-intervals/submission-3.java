class Solution {
    public int[][] merge(int[][] intervals) {
        // sort by start
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> out = new ArrayList<>();

        out.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            int prevEnd = out.get(out.size() - 1)[1];

            // if the start of interval overlaps with last interval
            if (start <= prevEnd) {
                out.get(out.size() - 1)[1] = Math.max(end, prevEnd);
            } else {
                out.add(intervals[i]);
            }
        }

        return out.toArray(new int[out.size()][2]);
        
    }
}
