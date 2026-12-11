class Solution {
    public boolean isAnagram(String s, String t) {

        int n = s.length();
        int m =  t.length();

        int f[] = new int[26];

        for(int i = 0; i < n; i++) f[s.charAt(i) - 'a']++;

        for(int i = 0; i < m; i++) f[t.charAt(i) - 'a']--;

        for(int i = 0; i < 26; i++){
            if(f[i] != 0) return false;
        }

        return true;
        
    }
}