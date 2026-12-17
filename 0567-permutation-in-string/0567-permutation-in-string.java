class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int map1[]=new int[26];
        int map2[]=new int[26];
        int n=s1.length();
        int m=s2.length();
        if (n > m) return false;

        for(int i=0;i<n;i++){
            map1[s1.charAt(i)-'a']++;
            map2[s2.charAt(i)-'a']++;
        }

        int low=0;
        int high=n;
        while(high<m){
            if(Arrays.equals(map1, map2)){
                return true;
            }else {
                map2[s2.charAt(low)-'a']--;
                map2[s2.charAt(high)-'a']++;
            }
            high++;
            low++;
        }
        return Arrays.equals(map1, map2);
    }
}