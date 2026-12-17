class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        if(intervals.length <= 1){

            return intervals;
        }
        int right = 0;

        for(int i = 1; i<intervals.length; i++){

            if(intervals[i][0]<= intervals [right][1]){
                intervals[right][1]= Math.max(intervals[i][1],intervals [right][1]);
            }
            else{

                right++;
                intervals[right] = intervals[i];
            }
        }

        return Arrays.copyOf(intervals,right+1);
    }
}
