class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk=new Stack<>();
        for(String t:tokens){
            if(t.equals("+") || t.equals("-")||t.equals("*")||t.equals("/")){
                int a=stk.pop();
                int b=stk.pop();
                if(t.equals("+")) stk.push(a+b);
                else if(t.equals("-")) stk.push(b-a);
                else if(t.equals("*")) stk.push(a*b);
                else stk.push(b/a);
            }else{
                stk.push(Integer.parseInt(t));
            }
        }
        return stk.peek();
    }
}