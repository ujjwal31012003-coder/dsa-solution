class Solution {
    public int maxVowels(String s, int k) {
      int count = 0;
      for(int i = 0; i < k; i++){
        char ch =  s.charAt(i);
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
            count ++;
        }
      }

    int maxVowels = count;

    for(int right = k; right < s.length(); right++){
        char outgoing = s.charAt(right - k);
        char incoming = s.charAt(right);
          // Remove outgoing vowel
            if (outgoing == 'a' || outgoing == 'e' ||
                outgoing == 'i' || outgoing == 'o' ||
                outgoing == 'u') {

                count--;
            }

            // Add incoming vowel
            if (incoming == 'a' || incoming == 'e' ||
                incoming == 'i' || incoming == 'o' ||
                incoming == 'u') {

                count++;
            }

            // Update maximum
            maxVowels = Math.max(maxVowels, count);
        }

        return maxVowels;
    }
}

       