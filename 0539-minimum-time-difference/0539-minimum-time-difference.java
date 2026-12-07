class Solution {
    public int getMinutes(String str){
        int a = Integer.parseInt(str.substring(0,2));
        int b = Integer.parseInt(str.substring(3,5));
        return a * 60 + b;
    }
    public int findMinDifference(List<String> timePoints) {
        int min = Integer.MAX_VALUE;
        int[] arr = new int[timePoints.size()];
        for(int i = 0; i < timePoints.size(); i++){
            arr[i] = getMinutes(timePoints.get(i));
        }
        Arrays.sort(arr);
        for(int i = 1; i < timePoints.size(); i++){
            int a = arr[i-1];
            int b = arr[i];
            int diff = Math.abs(a - b);
            min = Math.min(min,Math.min(diff,1440 - diff));
        }
        min = Math.min(min,1440 - arr[arr.length - 1] + arr[0]);
        return min;
    }
}