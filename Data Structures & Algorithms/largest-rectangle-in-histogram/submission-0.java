class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int max = 0;
        int i=0;

        while(i <= heights.length){
            int val = (i<heights.length) ? heights[i] : 0;

            if(st.isEmpty() || val >= heights[st.peek()]){
                st.push(i);
                i++;
            }else{
                int h = heights[st.pop()];
                int w = st.isEmpty() ? i : i - st.peek() - 1;
                max = Math.max(max,h*w);
            }
        }
        return max;
    }
}
