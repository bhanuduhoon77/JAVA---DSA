class Solution {
    public char shift(char ch,int i){
        int asci =(int) ch;
        int newAsci = asci + i;
        char newch = (char) newAsci;
        return newch;
    }
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=0; i<n;i++){
            if(i%2!=0){
                char ch = s.charAt(i-1);
                int x = s.charAt(i) -'0';
                sb.setCharAt(i,shift(ch,x));
            }
        }
        return sb.toString();
        
    }
}