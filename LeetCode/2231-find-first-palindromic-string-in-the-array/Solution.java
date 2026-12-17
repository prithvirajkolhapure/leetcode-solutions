class Solution {
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            int l = 0;
            int r = word.length() - 1;

            while (l < r) {
                if (word.charAt(l) != word.charAt(r)) 
                    break;

                l++;
                r--;
            }

            if (l >= r) 
                return word;
        }
        return "";
    }
}

// Compare the first and last characters, then move both pointers toward the center.
// - If the characters match, continue.
// - If they do not match, the word is not a palindrome.
// - If the pointers meet or cross without any mismatch, the word is a palindrome.



// class Solution {
//     public String firstPalindrome(String[] words) {
//         String ans="";
//         for(int i=0;i<words.length;i++){
//             StringBuilder sb=new StringBuilder(words[i]);
//             int left=0;
//             int right=sb.length()-1;
//             boolean isPalindrome = true;
//             while(left<right){
//                 if (sb.charAt(left) != sb.charAt(right)) {
//                     isPalindrome = false;
//                     break;
//                 }

//                 left++;
//                 right--;
//             }

//             if (isPalindrome) {
//                 return words[i];
//             }
//             }
//         }

//     }
// }
