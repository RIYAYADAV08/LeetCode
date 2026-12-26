
class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    TrieNode root = new TrieNode();

    public List<String> findWords(char[][] board, String[] words) {

        for (String word : words) {
            TrieNode curr = root;

            for (char ch : word.toCharArray()) {
                int index = ch - 'a';

                if (curr.children[index] == null) {
                    curr.children[index] = new TrieNode();
                }

                curr = curr.children[index];
            }

            curr.word = word;
        }

        List<String> result = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    private void dfs(char[][] board, int i, int j,
                     TrieNode node, List<String> result) {

        if (i < 0 || j < 0 || i >= board.length ||
            j >= board[0].length || board[i][j] == '#') {
            return;
        }

        char ch = board[i][j];
        TrieNode child = node.children[ch - 'a'];

        if (child == null) {
            return;
        }

        if (child.word != null) {
            result.add(child.word);
            child.word = null;
        }

        board[i][j] = '#';

        dfs(board, i + 1, j, child, result);
        dfs(board, i - 1, j, child, result);
        dfs(board, i, j + 1, child, result);
        dfs(board, i, j - 1, child, result);

        board[i][j] = ch;
    }
}
