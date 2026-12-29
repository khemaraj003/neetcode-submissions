class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map <String ,List<String>> res =new HashMap<>();
        for(String s:strs){
            int[] ct=new int[26];
            for(char c :s.toCharArray()){
                ct[c-'a']++;
            }
            String key=Arrays.toString(ct);
            res.putIfAbsent(key,new ArrayList<>());
            res.get(key).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
