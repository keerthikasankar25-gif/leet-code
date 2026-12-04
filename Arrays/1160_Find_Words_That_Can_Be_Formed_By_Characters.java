class Solution{
    public int countCharacter(String[] words, String chars){
        int[] arr= new int[26];
        for(char c: chars.toCharArray()){
            arr[c - 'a']++;
        }

        int sum = 0;
        for(String word: words){
            int[] temp = arr.clone();
            int i;
            for(i = 0;i<word.length();i++){
                char c=temp.charAt(i);
                if(temp[c - 'a'] > 0){
                    temp[c - 'a']--;
                }
                else{
                    break;
                }
            }
            if(i==word.length()){
                sum+=word.length();
            }
        }
        return sum;
    }
}