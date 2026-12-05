class Solution {
    public String resultingString(String s) {
        StringBuilder result=new StringBuilder();

        for(char ch:s.toCharArray()){
            if(result.length()>0){
                char prev=result.charAt(result.length()-1);
                int diff=Math.abs(prev-ch);

                if(diff==1|| diff==25){
                    result.deleteCharAt(result.length()-1);
                    continue;
                }
            }
            result.append(ch);
        }
        return result.toString();
    }
}