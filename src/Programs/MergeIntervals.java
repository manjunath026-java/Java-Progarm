//package Programs;
//
//
//import java.util.*;
//
//    class Interval {
//        int start;
//        int end;
//        Interval(int s, int e) {
//            this.start = s;
//            this.end = e;
//        }
//
//        @Override
//        public String toString() {
//            return "[" + start + "," + end + "]";
//        }
//    }
//
//    class solution {
//        public ArrayList<Interval> insert(ArrayList<Interval> intervals, Interval newInterval) {
//            ArrayList<Interval> result = new ArrayList<>();
//
//            for (Interval interval : intervals) {
//                if (interval.end < newInterval.start) {
//                    result.add(interval); // No overlap, comes before
//                } else if (interval.start > newInterval.end) {
//                    result.add(newInterval); // No overlap, comes after
//                    newInterval = interval; // Update newInterval
//                } else {
//                    // Overlapping intervals, merge
//                    newInterval.start = Math.min(newInterval.start, interval.start);
//                    newInterval.end = Math.max(newInterval.end, interval.end);
//                }
//            }
//
//            result.add(newInterval); // Add the last interval
//            return result;
//        }
//        public class Main {
//            public static void main(String[] args) {
//                ArrayList<Interval> intervals = new ArrayList<>();
//                intervals.add(new Interval(1, 2));
//                intervals.add(new Interval(3, 5));
//                intervals.add(new Interval(6, 7));
//                intervals.add(new Interval(8, 10));
//                intervals.add(new Interval(12, 16));
//
//                Interval newInterval = new Interval(4, 9);
//
//                Solution sol = new Solution();
//                ArrayList<Interval> result = sol.insert(intervals, newInterval);
//
//                System.out.println("Merged Intervals:");
//                for (Interval interval : result) {
//                    System.out.println(interval);
//                }
//            }
//        }
//
//    }
//
