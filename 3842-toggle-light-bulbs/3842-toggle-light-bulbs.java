class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        for (int key : freq.keySet()) {
            if (freq.get(key) % 2 == 1) {
                ans.add(key);
            }
        }

        Collections.sort(ans);

        return ans;
    }
}