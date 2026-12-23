class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        long ending = 0, total = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            ending += i - last[c];
            total += ending;
            last[c] = i;
        }
        return total;
    }
}