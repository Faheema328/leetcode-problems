class Solution {
    public String reformatNumber(String number) {
        String s=number.replaceAll("[^0-9]","");//Remove all non-digit chars such as spaces and hyphens-->[^0-9] matches everything except digits-->Replace matched chars(all non-digit chars) with an empty string
        StringBuilder result=new StringBuilder();//Use StringBuilder bcoz it is mutable and efficiently appends digits and hyphens without creating new String objects

        int i=0;//Track the starting index of the unprocessed digits
        while(s.length()-i > 4){//Continue extracting groups of 3 while more than 4 digits remain--> s.length() - i gives the number of remaining(unprocessed) digits-->Stop at 4 or fewer digits to avoid a single-digit group
            result.append(s.substring(i,i+3));//Extract 3 digits starting from index 'i'
            result.append("-");//Add a hyphen b/n the two groups
            i=i+3;//Move the starting index forward by 3
        }
        if(s.length()-i == 4){//If exactly 4 digits remain, split them into two groups of 2
            result.append(s.substring(i,i+2));//Extract the first 2 remaining(unprocessed) digits
            result.append("-");
            result.append(s.substring(i+2));//Append the last 2 digits
        }
        else{
            result.append(s.substring(i));//If 2 or 3 digits remain, append them directly
        }
        return result.toString();//Convert StringBuilder into a String and return it
    }
}
/* Practical Approach:
Remove all non-digit characters
Extract groups of 3 while more than 4 digits remain
Split 4 remaining digits into two groups of 2
Append the remaining 2 or 3 digits
Return the formatted string */