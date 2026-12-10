class Solution {
    public String[] findWords(String[] words) {
        Set<Character> row1=new HashSet<>();
        Set<Character> row2=new HashSet<>();
        Set<Character> row3=new HashSet<>();
        for(Character ch:"qwertyuiop".toCharArray()){
            row1.add(ch);
        }
        for(Character ch:"asdfghjkl".toCharArray()){
            row2.add(ch);
        }
        for(Character ch:"zxcvbnm".toCharArray()){
            row3.add(ch);
        }
        ArrayList<String> ans=new ArrayList<>();
        for(String word:words){
            String lower=word.toLowerCase();
            char first=lower.charAt(0);
            Set<Character> selectedRow;
            if(row1.contains(first)){
                selectedRow=row1;
            }
            else if(row2.contains(first)){
                selectedRow=row2;
            }
            else{
                selectedRow=row3;
            }
            boolean valid=true;
            for(Character ch:lower.toCharArray()){
                if(!selectedRow.contains(ch)){
                    valid=false;
                    break;
                }
            }
            if(valid){
                ans.add(word);
            }
        }
        return ans.toArray(new String[0]);
    }
}