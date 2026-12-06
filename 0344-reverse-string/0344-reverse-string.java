class Solution{
    public void reverseString(char[] c){
        Stack<Character> st = new Stack<>();
        for(int i=0; i<c.length;i++){
            st.push(c[i]);
        }
        int i=0;
        while(!st.isEmpty()){
            c[i]=st.pop();
            i++;
        }
    }
}