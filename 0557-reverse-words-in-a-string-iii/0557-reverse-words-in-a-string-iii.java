class Solution {
    public String reverseWords(String s) {
        String words[] = s.split(" ");

        StringBuilder res = new StringBuilder();

        for(int i = 0; i<words.length; i++){
            res.append(reverse(words[i]));

             if (i < words.length - 1) {
                res.append(" ");
            }
        }
        return res.toString();
               
    }

     public String reverse(String word) {
            int l = 0;
            int r = word.length()-1;
            char[] arr = word.toCharArray();

            while(l < r){
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;

                l++; r--; 
            }

            return new String(arr);
        }
 
}