class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            map1.put(ransomNote.charAt(i),map1.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            map2.put(magazine.charAt(i),map2.getOrDefault(magazine.charAt(i),0)+1);
        }
       String s1=ransomNote;
       String s2=magazine;
       boolean ans=false;
       for(int i=0;i<s1.length();i++){
        if(map2.containsKey(s1.charAt(i))){
            if(map1.get(s1.charAt(i))<=map2.get(s1.charAt(i))){
                ans=true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    
       }
           return ans;
    }
}