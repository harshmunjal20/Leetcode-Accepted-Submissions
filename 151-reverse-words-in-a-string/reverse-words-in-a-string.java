class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] words = s.split("\\s+");
        List<String> wordsList = new ArrayList<>(List.of(words));
        Collections.reverse(wordsList);
        return String.join(" ", wordsList);
    }
}