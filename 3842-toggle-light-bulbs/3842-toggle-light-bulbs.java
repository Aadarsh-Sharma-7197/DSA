class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for(int i = 0; i < bulbs.size(); i++){
            if(arr[bulbs.get(i)] == 1)
                arr[bulbs.get(i)] = 0;
            else
                arr[bulbs.get(i)] = 1;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < arr.length; i++)
            if(arr[i] == 1)
                ans.add(i);
        return ans;
    }
}