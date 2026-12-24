import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int k = s1.length();

        if (s1.length() > s2.length()) {
            return false;
        }

        // Step 1: Frequency of s1
        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        // Step 2: Frequency of first window
        int[] window = new int[26];

        for (int i = 0; i < k; i++) {
            window[s2.charAt(i) - 'a']++;
        }

        // Step 3: Check first window
        if (Arrays.equals(freq, window)) {
            return true;
        }

        // Step 4: Slide the window
        for (int right = k; right < s2.length(); right++) {

            // Remove outgoing character
            window[s2.charAt(right - k) - 'a']--;

            // Add incoming character
            window[s2.charAt(right) - 'a']++;

            // Check frequencies
            if (Arrays.equals(freq, window)) {
                return true;
            }
        }

        return false;
    }
}