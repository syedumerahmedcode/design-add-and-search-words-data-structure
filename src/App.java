import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Design a data structure that supports adding new words and finding if a string matches any previously added string.
        
        Implement the WordDictionary class:
        
        WordDictionary() Initializes the object.
        void addWord(word) Adds word to the data structure, it can be matched later.
        bool search(word) Returns true if there is any string in the data structure that matches word or false otherwise. word may contain dots '.' where dots can be matched with any letter.
        
        
        Example:
        
        Input
        ["WordDictionary","addWord","addWord","addWord","search","search","search","search"]
        [[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]
        Output
        [null,null,null,null,false,true,true,true]
        
        Explanation
        WordDictionary wordDictionary = new WordDictionary();
        wordDictionary.addWord("bad");
        wordDictionary.addWord("dad");
        wordDictionary.addWord("mad");
        wordDictionary.search("pad"); // return False
        wordDictionary.search("bad"); // return True
        wordDictionary.search(".ad"); // return True
        wordDictionary.search("b.."); // return True
        
         */
        
         WordDictionary wordDictionary = new WordDictionary();

        // Add words to the dictionary
        wordDictionary.addWord("bad");
        wordDictionary.addWord("dad");
        wordDictionary.addWord("mad");

        // Test search functionality
        List<String> searchQueries = List.of("pad", "bad", ".ad", "b..", "d.b");

        // Display test input and results
        System.out.println("Test Input:");
        for (String query : searchQueries) {
            boolean found = wordDictionary.search(query);
            System.out.println("Search for \"" + query + "\": " + found);
        }
    }
}
