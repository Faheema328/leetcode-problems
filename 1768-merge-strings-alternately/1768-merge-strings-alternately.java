class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0,j=0;//Initialize indices to track characters in both strings
        StringBuilder sb=new StringBuilder();//Use StringBuilder(since mutable, appending can be done efficiently) to construct the merged string
        while(i<word1.length() && j<word2.length()){//Use && bcoz both strings must have chars to access-->Using || may cause StringIndexOutOfBoundsException
            sb.append(word1.charAt(i));//Append the current char from word1
            sb.append(word2.charAt(j));//Append the current char from word2
            i++;//Move both indices to their next positions
            j++;
        }
        while(i<word1.length()){//Append remaining chars if word1 is longer-->This loop is skipped if word1 is already completely processed
            sb.append(word1.charAt(i));
            i++;
        }
        while(j<word2.length()){
            sb.append(word2.charAt(j));
            j++;
        }
        return sb.toString();//If both strings have equal lengths, both remaining loops are skipped
    }
}
/* Practical Approach:
Initialize two indices to traverse both strings
Append characters alternately while both strings have characters
Append the remaining characters from whichever string is longer
Convert the StringBuilder into a string and return the result */