class Trie {
    class TrieNode {
        Boolean isEOW;
        TrieNode[] child;
        
        TrieNode() {
           isEOW = false;
           child = new TrieNode[26];
        }
    }
    TrieNode root;
    
    public Trie() {
       root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode crawler = root;
        for(int i =0;i<word.length();i++){
            char ch = word.charAt(i);
            int idx = ch-'a';
        if(crawler.child[idx]==null){
            crawler.child[idx] = new TrieNode();
        }
        crawler = crawler.child[idx];
        }
        crawler.isEOW = true;
    }
    
    public boolean search(String word) {
        TrieNode crawler =root;
        for(int i =0;i<word.length();i++){
            char ch = word.charAt(i);
            int idx = ch-'a';
        if(crawler.child[idx]==null){
            return false;
        }
        crawler = crawler.child[idx];
        }
        
        return crawler.isEOW;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode crawler = root;
        
        for(int i =0;i<prefix.length();i++){
            char ch = prefix.charAt(i);
            int idx = ch-'a';
        if(crawler.child[idx]==null){
            return false;
        }
        crawler = crawler.child[idx];
        }
        
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */