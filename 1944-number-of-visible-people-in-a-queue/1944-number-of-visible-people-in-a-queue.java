class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int[] ans=new int[heights.length];
        for(int i=0;i<heights.length;i++){ans[i]=0;}
        Stack<Integer> stack=new Stack<>();
        for(int i=heights.length-1;i>=0;i--){
            while(!stack.isEmpty() && heights[i]>heights[stack.peek()]){
                stack.pop();
                ans[i]++;
            }
            if(!stack.isEmpty())ans[i]++;
            stack.push(i);
        }
        return ans;
    }
}