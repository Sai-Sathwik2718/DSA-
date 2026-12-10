class Solution {
    public String decodeString(String s) {
        Stack<Character> stk=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch!=']'){
                stk.push(ch);
            }else{
                StringBuilder str=new StringBuilder();
                while(stk.peek()!='['){
                    str.insert(0,stk.pop());
                }
                stk.pop();
                StringBuilder num=new StringBuilder();
                while(!stk.isEmpty() && Character.isDigit(stk.peek())){
                    num.insert(0,stk.pop());
                }
                int repeat=Integer.parseInt(num.toString());
                StringBuilder repeated=new StringBuilder();
                for(int i=0;i<repeat;i++){
                    repeated.append(str);
                }
                for(char c:repeated.toString().toCharArray()){
                    stk.push(c);
                }
            }
        }
        StringBuilder res=new StringBuilder();
        while(!stk.isEmpty()){
            res.insert(0,stk.pop());
        }
        return res.toString();
    }
}