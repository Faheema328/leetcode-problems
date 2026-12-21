class Solution {
    public String addBinary(String a, String b) {
        int i=a.length()-1;//Last valid index of string 'a'
        int j=b.length()-1;

        StringBuilder result=new StringBuilder();//Stores binary digits efficiently bcoz String is immutable and StringBuilder is mutable

        int carry=0;
        while(i>=0 || j>=0){//Continue until both strings are exhausted, even if one string finishes earlier
            int x=(i>=0) ? a.charAt(i)-'0' : 0;//Convert the char of a into an integer if the index is valid, otherwise use 0(when index < 0 i.e '(-1)')
            int y=(j>=0) ? b.charAt(j)-'0' : 0;//Get bit or use '0'

            int sum=x+y+carry;//Add both the curr bits and prev carry
            result.append(sum%2);//Store the curr binary digit
            carry=sum/2;//Calculate the next carry

            i--;//Move left in both 'a' and 'b'
            j--;
        }
        if(carry==1){//Check for the remaining carry and append it too
            result.append(carry);
        }
        return result.reverse().toString();//Reverse and convert to String
    }
}
/* Practical Approach:
Initialize two pointers at the last indices of both strings
Traverse both strings from right to left
Convert binary characters into integers and use 0 for missing digits
Add both digits along with the previous carry
Store sum % 2 and calculate carry using sum / 2
Append the remaining carry if present
Reverse the result and convert it into a String */