class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        for(int num : bulbs){
            count[num]++;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i <= 100; i++){
            if (count[i] % 2 != 0) {
                ans.add(i);
            }
        }
        return ans;
        
    }
}