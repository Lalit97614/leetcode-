
class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            String word = queries[i];
            for (int j = 0; j < dictionary.length; j++) {
                String target = dictionary[j];
                int count = 0;
                for (int k = 0; k < word.length(); k++) {
                    if (word.charAt(k) != target.charAt(k)) {
                        count++;
                    }
                }
                if (count <= 2) {
                    list.add(word);
                    break;
                }
            }
        }
        return list;
    }
}
