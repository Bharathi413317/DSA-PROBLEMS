class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
       
        for(int i=0;i<tokens.length;i++){
            String a=tokens[i];
           
                 if(a.equals("+")){
                     int k=st.pop();
                     int b=st.pop();
                    st.push(k+b);
                }else if(a.equals("-")){
                     int k=st.pop();
                int b=st.pop();
                    st.push(b-k);

                }else if(a.equals("*")){
                     int k=st.pop();
                int b=st.pop();
                    st.push(k*b);
                }else if(a.equals("/")){
                     int k=st.pop();
                     int b=st.pop();
                    st.push(b/k);
                }else{
            int t=Integer.parseInt(a);
            
                    st.push(t);
            
                }
                
               
            }

        return st.pop();
    }
}