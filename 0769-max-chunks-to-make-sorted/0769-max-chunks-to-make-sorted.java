class Solution {
    public int maxChunksToSorted(int[] arr) {
        int sum =0, es=0, chunk =0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            es +=i;
            if(es==sum) chunk++;
        }
        return chunk;
    }
}