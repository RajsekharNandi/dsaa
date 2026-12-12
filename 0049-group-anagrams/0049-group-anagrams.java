class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        
        for (String i : strs) {
            char[] a = i.toCharArray();
            Arrays.sort(a);
            String s = new String(a);
            
            if (!m.containsKey(s)) {
                m.put(s, new ArrayList<>());
            }
            m.get(s).add(i);
        }
        
        List<List<String>> res = new ArrayList<>(m.values());
        return res;
    }
}
