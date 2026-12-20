class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq=new int[27];//Stores the freq of each lowercase English letter available in the string magazine-->'a' maps to index 0, 'b' to 1

        for(int i=0;i<magazine.length();i++){//Traverse the string magazine to count all available chars
            char ch=magazine.charAt(i);
            freq[ch-'a']++;//Subtract 'a' from 'ch' to convert the char into an array index b/n 0 and 25-->Increment its frequency by 1(to count the no. of times an alphabet occurs)
        }
        for(int j=0;j<ransomNote.length();j++){//Traverse ransomNote to check whether every required char is available in the string magazine
            char ch=ransomNote.charAt(j);

            if(freq[ch-'a']==0){//If its frequency is 0, no occurrence of this char is available to use
                return false;
            }
            else{
                freq[ch-'a']--;//Decrease the frequency by '1' bcoz one available occurrence of this char is used-->Each occurrence can be used only once
            }
        }
        return true;//If the loop completes, every required char was successfully found and used
    }
}
/* Practical Approach:
Create a frequency array for 26 lowercase letters
Count characters available in magazine
Traverse ransomNote and check each required character
Return false if a required character is unavailable
Decrease its frequency after using it
Return true if all characters are available */