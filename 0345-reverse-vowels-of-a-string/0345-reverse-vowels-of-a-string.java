class Solution {
    public String reverseVowels(String s) {
        String vowels="aeiouAEIOU";
        char ar[]= s.toCharArray();
        int i=0;
        int j=ar.length-1;
        while(i<j){
            if(vowels.indexOf(ar[i])==-1){
                i++;
            }
            else if(vowels.indexOf(ar[j])==-1){
                j--;
            }
            else{
                char temp=ar[i];
                ar[i]= ar[j];
                ar[j]=temp;
                i++;
                j--;
            }
        }
        return new String(ar);
    }
}