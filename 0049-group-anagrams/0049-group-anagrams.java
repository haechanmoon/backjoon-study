/*
이거 풀이법을 한번 같이 게획을 세워보자.
일단 단어들을 다 정렬하면 댐. 그리고 그게 아마 키가 될 것이야. 정렬한게 키가 되고 그 키에 value들이 달려 있겠지? 
그러면 어떻게 구현을 하는게 맞을까...
*/

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] cArr = s.toCharArray();
            Arrays.sort(cArr);
            String key = new String(cArr);

            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(s);
            map.put(key, list);
        }   
        return new ArrayList<>(map.values());
    }
}