class Solution{
    public int maxLengthBetweenTwoEqualCharacter(String s){
        int max = -1;
        for(int i=0 ;i<s.length();i++){
            for(int j= i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    int length = j-i-1;
                    max=Math.max(max,length);
                }
            }
        }
        return max;
    }
}