class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] words= s.split("\\s+");
        Stack<String> st= new Stack<>();
        StringBuilder res= new StringBuilder();
        for(int i=0; i<words.length; i++){
            st.push(words[i]);
        }
        while(!st.isEmpty()){
            res.append(st.pop());
            if(!st.isEmpty()){
                res.append(" ");
            }
        }
        return res.toString();
    }
}