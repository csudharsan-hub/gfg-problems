class Solution {
    public int longestValidParentheses(String s) {
        if(s.length() == 0) return 0;
        Stack<Integer> stack = new Stack<>();
        int count = 0;
        int max = 0;
        stack.push(-1);
        for(int i = 0;i< s.length();i++){
            char c = s.charAt(i);
            if(c == '('){
                stack.push(i);
            }else{
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i);
                }else{
                    count = i-stack.peek();
                    max = Math.max(max,count);
                }
            }
        }
        

        return max;
    }
}