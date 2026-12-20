class Solution {
    public static int[] findNse(int[] arr){
        int[] nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            nse[i] = (st.isEmpty())? arr.length:st.peek();
            st.push(i);
        }
        return nse;
    }
    public static int[] findPsee(int[] arr){
        int[] psee = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            psee[i] = (st.isEmpty())? -1:st.peek();
            st.push(i);
        }
        return psee;
    }
    public static int[] findNge(int[] arr){
        int[] nge = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }
            nge[i] = (st.isEmpty())? arr.length:st.peek();
            st.push(i);
        }
        return nge;
    }
    public static int[] findPgee(int[] arr){
        int[] pgee = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            pgee[i] = (st.isEmpty())? -1:st.peek();
            st.push(i);
        }
        return pgee;
    }
    public static long MinSubarraySum(int[] arr){
        long sum = 0;
        int[] psee = findPsee(arr);
        int[] nse = findNse(arr);
        for(int i=0;i<arr.length;i++){
            int left = i - psee[i];
            int right = nse[i] - i;
            sum += (left*right*1L)*arr[i];
        }
        return sum;
    }
    public static long MaxSubarraySum(int[] arr){
        long sum = 0;
        int[] pgee = findPgee(arr);
        int[] nge = findNge(arr);
        for(int i=0;i<arr.length;i++){
            int left = i - pgee[i];
            int right = nge[i] - i;
            sum += (left*right*1L)*arr[i];
        }
        return sum;
    }
    public long subArrayRanges(int[] nums) {
        return MaxSubarraySum(nums) - MinSubarraySum(nums);
    }
}