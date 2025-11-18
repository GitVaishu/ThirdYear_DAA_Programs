import java.util.*;

public class HuffmanCode {

    /**
     * Node class for the Huffman Tree. Implements Comparable for the PriorityQueue.
     */
    static class HuffmanNode implements Comparable<HuffmanNode> {
        char character;
        int frequency;
        HuffmanNode left;
        HuffmanNode right;

        // Constructor for leaf nodes (Step 3)
        public HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
            this.left = null;
            this.right = null;
        }

        // Constructor for internal nodes (Step 11)
        public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.character = '\0'; // Internal nodes don't represent a specific character
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }

        // PriorityQueue orders nodes by frequency (Step 6)
        @Override
        public int compareTo(HuffmanNode other) {
            return this.frequency - other.frequency;
        }
    }

    /**
     * Step 1: Calculates character frequencies from the input text.
     */
    public static Map<Character, Integer> calculateFrequencies(String text) {
        Map<Character, Integer> frequencies = new HashMap<>();
        if (text == null || text.isEmpty()) {
            return frequencies;
        }
        for (char c : text.toCharArray()) {
            frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
        }
        return frequencies;
    }

    /**
     * Steps 3-16: Builds the Huffman Tree using a Priority Queue.
     */
    public static HuffmanNode buildHuffmanTree(Map<Character, Integer> frequencies) {
        // Edge Case: Empty frequencies map (empty input text)
        if (frequencies.isEmpty()) {
            return null;
        }

        // Step 5: Insert one-node trees into a Priority Queue (PQ)
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            // Step 3 & 4: Create a one-node tree
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // Step 7: While there are more than one tree in PQ
        while (pq.size() > 1) {
            // Step 9-10: Dequeue the two lowest-frequency trees
            HuffmanNode t1 = pq.poll(); // t1 = left
            HuffmanNode t2 = pq.poll(); // t2 = right

            // Step 11-13: Create a new tree 't'
            // The frequency of 't' is the sum of t1 and t2's frequencies
            HuffmanNode t = new HuffmanNode(t1.frequency + t2.frequency, t1, t2);

            // Step 14-15: Enqueue the new tree 't'
            pq.add(t);
        }

        // Edge Case: Single character input (e.g., "aaaaa"). The PQ will only have one node.
        return pq.poll();
    }

    /**
     * Steps 17-18: Generates Huffman Codes by traversing the tree.
     */
    public static Map<Character, String> generateCodes(HuffmanNode root) {
        Map<Character, String> huffmanCodes = new HashMap<>();
        
        // Edge Case: The tree is null (empty input text)
        if (root == null) {
            return huffmanCodes;
        }
        
        // Edge Case: Single character input.
        // The tree has only one node (the root, which is a leaf).
        if (root.left == null && root.right == null) {
            // Assign a code of "0" or "1" (arbitrary)
            huffmanCodes.put(root.character, "0");
            return huffmanCodes;
        }
        
        // Standard tree traversal
        traverseTree(root, "", huffmanCodes);
        return huffmanCodes;
    }
    
    // Recursive helper function for traversal
    private static void traverseTree(HuffmanNode node, String code, Map<Character, String> huffmanCodes) {
        if (node == null) {
            return;
        }
        
        // Check if it's a leaf node (contains a character)
        if (node.left == null && node.right == null) {
            huffmanCodes.put(node.character, code);
            return;
        }

        // Step 17: Go left, assign '0'
        traverseTree(node.left, code + "0", huffmanCodes);
        
        // Step 18: Go right, assign '1'
        traverseTree(node.right, code + "1", huffmanCodes);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Huffman Code Generator ---");
        System.out.print("Enter the text to compress: ");
        
        String inputText;
        try {
            inputText = scanner.nextLine();
        } finally {
            scanner.close();
        }

        // Edge Case: Empty input text
        if (inputText.isEmpty()) {
            System.out.println("Input text is empty. No compression possible.");
            return;
        }

        System.out.println("\n1. Calculating Frequencies...");
        Map<Character, Integer> frequencies = calculateFrequencies(inputText);
        System.out.println("Frequencies: " + frequencies);

        System.out.println("\n2. Building Huffman Tree...");
        HuffmanNode root = buildHuffmanTree(frequencies);
        
        // This should not happen if inputText is not empty, but good for safety
        if (root == null) {
             System.out.println("Error: Tree root is null.");
             return;
        }

        System.out.println("\n3. Generating Huffman Codes...");
        Map<Character, String> huffmanCodes = generateCodes(root);
        
        // --- Output ---
        System.out.println("\nHuffman Codes:");
        huffmanCodes.entrySet().stream()
            .sorted(Map.Entry.comparingByKey()) // Sort by character for clean output
            .forEach(entry -> System.out.println("'" + entry.getKey() + "': " + entry.getValue()));
            
        // --- Compression Demonstration ---
        String compressedBitString = compress(inputText, huffmanCodes);
        
        System.out.println("\nOriginal Text Length (chars): " + inputText.length());
        System.out.println("Compressed Bit String Length (bits): " + compressedBitString.length());
        System.out.println("Compression Ratio (Estimated: Bits/Char): " + 
        (double)compressedBitString.length() / inputText.length());
        
        // System.out.println("\nCompressed Bits: " + compressedBitString); // Optional: Print the long bit string
    }
    
    // Helper function to demonstrate compression
    public static String compress(String text, Map<Character, String> huffmanCodes) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(huffmanCodes.get(c));
        }
        return sb.toString();
    }
}