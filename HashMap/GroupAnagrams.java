class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char ch[]=strs[i].toCharArray();
            Arrays.sort(ch);
            String s1=new String(ch);
            if(map.containsKey(s1)){
                map.get(s1).add(strs[i]);
            }
            else{
                List<String> ans=new ArrayList<>();
                ans.add(strs[i]);
                map.put(s1,ans);
            }
        }
        return new ArrayList<>(map.values());
    }
}