class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hashMap = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = String.valueOf(charArray);

            List<String> group = hashMap.getOrDefault(sortedStr, new ArrayList<>());
            group.add(str);
            hashMap.put(sortedStr, group);
        }

        return new ArrayList<>(hashMap.values());
    }
}