class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[prices.length];
        for(int i=0;i<prices.length;i++){
            while(!st.isEmpty() && prices[st.peek()]>=prices[i]){
                int x = st.pop();
                ans[x] = prices[x] - prices[i];
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int x = st.pop();
            ans[x] = prices[x];
        }
        return ans;
    }
}