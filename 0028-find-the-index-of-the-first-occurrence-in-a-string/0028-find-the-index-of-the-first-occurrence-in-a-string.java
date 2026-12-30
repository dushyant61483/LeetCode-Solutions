class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if(m > n) return -1;
        for(int i = 0 ; i < n ; i++){
                for(int j = 0 ; j < m ; j++){
                    if(i+j<n && haystack.charAt(j+i) != needle.charAt(j)) break;
                    if(j==m-1 &&i+j<n && haystack.charAt(j+i) == needle.charAt(j)) return i;
                }
            }
        
        return -1;
    }
}