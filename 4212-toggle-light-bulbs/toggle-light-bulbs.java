class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        boolean duplicate[] = new boolean[101];
        Arrays.fill(duplicate, false);

        for (int i = 0; i < n; i++) {
            int bulb = bulbs.get(i);
            if (duplicate[bulb] == false) {
                duplicate[bulb] = true;
            } else {
                duplicate[bulb] = false;
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (duplicate[i] == true) {
                ans.add(i);
            }
        }

        return ans;
    }
}
