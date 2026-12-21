import java.util.Scanner;

class TrieNode {
    boolean EOW = false;
    TrieNode links[] = new TrieNode[26];

    boolean containsKey(char ch) {
        return links[ch - 'a'] != null;
    }

    TrieNode get(char ch) {
        return links[ch - 'a'];
    }

    void put(char c, TrieNode node) {
        links[c - 'a'] = node;
    }

    void setEnd() {
        EOW = true;
    }

    boolean isEnd() {
        return EOW;
    }
}

public class prefixTree {
    private TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (!curr.containsKey(ch)) {
                curr.put(ch, new TrieNode());
            }

            curr = curr.get(ch);
        }

        curr.setEnd();
        System.out.println("The word " + word + " was added successfully!");
    }

    public void search(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (!curr.containsKey(ch)) {
                System.out.println("The word " + word + " does not exist.");
                return;
            }

            curr = curr.get(ch);
        }

        if (curr.isEnd()) {
            System.out.println("The word " + word + " exists!");
        } else {
            System.out.println("The word " + word + " does not exist.");
        }
    }

    public void startsWith(String prefix) {
        TrieNode curr = root;

        for (int i = 0; i < prefix.length(); i++) {
            char ch = prefix.charAt(i);

            if (!curr.containsKey(ch)) {
                System.out.println("No word exists with prefix " + prefix);
                return;
            }

            curr = curr.get(ch);
        }

        System.out.println("A word exists with prefix " + prefix);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        prefixTree pt = new prefixTree();
        int choice = 0;

        do {
            System.out.println("\nMenu");
            System.out.println("1. Insert new word");
            System.out.println("2. Search a word");
            System.out.println("3. Search a prefix");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter the word: ");
                    String word = sc.nextLine();
                    pt.insert(word);
                    break;

                case 2:
                    System.out.print("Enter the word to search: ");
                    String target = sc.nextLine();
                    pt.search(target);
                    break;

                case 3:
                    System.out.print("Enter the prefix: ");
                    String check = sc.nextLine();
                    pt.startsWith(check);
                    break;

                case 4:
                    System.out.println("Menu exited successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}