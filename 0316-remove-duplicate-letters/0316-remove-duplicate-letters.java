class Solution {
    public String removeDuplicateLetters(String s) {
        int[] freq = new int[26];
        boolean[] vis = new boolean[26];
        char[] arr = s.toCharArray();
        Stack<Character> st = new Stack<>();
        for(char c:arr)
            freq[c-'a']++;
        int i=0;
        for(char c:arr){
            i = c-'a';
            freq[i]--;
            if(vis[i])
                continue;
            while(!st.isEmpty() && freq[st.peek()-'a']!=0 && c<st.peek())
                vis[st.pop()-'a']=false;
            st.push(c);
            vis[i] = true;
            
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.insert(0,st.pop());
        }
        return sb.toString();
    }
}