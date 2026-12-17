class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int len = temperatures.length;
        int arr[] = new int[len];
        Stack<Integer>stk = new Stack<>();

        for(int i=0;i<len;i++){
            while(!stk.isEmpty() && temperatures[i]>temperatures[stk.peek()]){
                int prev = stk.pop();
                arr[prev] = i-prev;
            }
            stk.push(i);
        }
        return arr;
    }
}