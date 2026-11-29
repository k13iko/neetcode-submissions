/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        if (intervals.size() == 0) {
            return 0;
        }

        PriorityQueue<Interval> rooms = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));
        rooms.add(intervals.get(0));

        for (int i = 1; i < intervals.size(); i++) {
            int start = intervals.get(i).start;
            
            if (start < rooms.peek().end) {
                rooms.add(intervals.get(i));
            } else {
                rooms.poll();
                rooms.add(intervals.get(i));
            }
        }

        return rooms.size();
    }
}
