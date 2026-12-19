class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] mapST=new int[128];//Size 128 covers all ASCII characters(0–127),including special characters-->mapST tracks mappings from s to t-->Initially, all values are 0 (unmapped)
        int[] mapTS=new int[128];

        for(int i=0;i<s.length();i++){//Traverse both strings char by char
            char a=s.charAt(i);//Char numeric values act as array indexes-->Ex: 'a' -→index 97
            char b=t.charAt(i);

            if(mapST[a] != mapTS[b]){//Compare mapping markers in both directions-->Different markers mean an inconsistent mapping
                return false;
            }
            mapST[a]=i+1;//Store the same marker in both arrays-->Use i + 1 bcoz '0' means unmapped-->At index 0, store 1 instead of 0
            mapTS[b]=i+1;
        }
        return true;//All mappings are consistent
    }
}
/* Practical Approach:
Create two arrays for bidirectional mapping
Use character codes as array indexes
Traverse both strings simultaneously
Compare mapping markers
Return false if markers differ
Store i + 1 because 0 means unmapped
Return true if all mappings are consistent */