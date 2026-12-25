class Solution {
    public List<Integer> findAnagrams(String s, String p) {
   List<Integer> result = new ArrayList<>();

   int k = p.length();
   if(p.length() > s.length()) {
    return result;
   }
   int[] freq = new int[26];
   for(int i = 0; i < p.length(); i++){
    freq[p.charAt(i) - 'a']++;
   }
   int[] window = new int[26];

   for (int i = 0; i < k; i++){
    window[s.charAt(i) - 'a']++;
   }
   if (Arrays.equals(freq,window)){
    result.add(0);
   }
   for (int right = k; right < s.length(); right++){
    window[s.charAt(right -k) - 'a']--;
    window[s.charAt(right) - 'a']++;
   
   if (Arrays.equals(freq,window)) {
    result.add(right-k + 1);
   }
    }
    return result;



        
    }
}