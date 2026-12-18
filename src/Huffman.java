public class Huffman {
    private static final String SYMBOLS = "ABCDEF";

    private HuffNode root;
    private final String[] codes = new String[6];
    private final int[] freq = new int[6];
    private int distinct;
    private int nextOrder = 1; 


    public static void run(String input, String extraBits) {
        String s = input.trim().toUpperCase();
        for (int i = 0; i < s.length(); i++) {
            if (SYMBOLS.indexOf(s.charAt(i)) < 0) {
                System.out.println("[ERROR] Report may only contain symbols A-F. Bad character: '"
                        + s.charAt(i) + "'");
                return;
            }
        }
        new Huffman().execute(s, extraBits);
    }

    private void execute(String s, String extraBits) {
        int L = s.length();
        System.out.println();
        System.out.println("=== HUFFMAN COMPRESSION REPORT ===");
        System.out.println("S = " + (L == 0 ? "(empty)" : shorten(s)) + "   L = " + L);

        
        if (L == 0) {
            System.out.println("Empty report: no tree is built.");
            System.out.println("Encoded : (empty)   B = 0");
            String d = decode("");
            System.out.println("Decoded : (empty)");
            System.out.println("Check   : Decode(Encode(S)) == S -> " + (d.equals(s) ? "OK" : "FAIL"));
            System.out.println("Compression ratio: not computable (L = 0)");
            testExtra(extraBits);
            return;
        }

        countFrequencies(s);
        printFrequencies();

        System.out.println("--- Building tree ---");
        buildTree();
        if (distinct == 1) {
            System.out.println("Only one distinct symbol: tree is a single leaf, its code is 0.");
        }

        assignCodes(root, "");
        System.out.println("--- Final tree (left edge = 0, right edge = 1) ---");
        printTree(root, "", "");
        printCodeTable();

        String bits = encode(s);
        int B = bits.length();
        System.out.println("Encoded : " + shorten(bits) + "   B = " + B);

        String d = decode(bits);
        boolean ok = (d != null && d.equals(s));
        System.out.println("Decoded : " + (d == null ? "(invalid)" : shorten(d)));
        System.out.println("Check   : Decode(Encode(S)) == S -> " + (ok ? "OK" : "FAIL"));

        long fixed = 3L * L;
        double ratio = (double) B / fixed;
        double reduction = 100.0 * (1.0 - ratio);
        System.out.println(String.format(java.util.Locale.US,
                "Fixed 3-bit size = %d bits | Huffman B = %d bits", fixed, B));
        System.out.println(String.format(java.util.Locale.US,
                "Ratio = B / (3*L) = %.4f   |   Reduction = %.2f%%", ratio, reduction));

        testExtra(extraBits);
    }

    
    private void countFrequencies(String s) {
        for (int i = 0; i < s.length(); i++) {
            freq[SYMBOLS.indexOf(s.charAt(i))]++;
        }
    }

    
    private void buildTree() {
        HuffNode[] forest = new HuffNode[6];
        int size = 0;
        for (int i = 0; i < 6; i++) {
            if (freq[i] > 0) {
                forest[size++] = new HuffNode(SYMBOLS.charAt(i), freq[i], nextOrder++);
            }
        }
        distinct = size;
        int step = 1;

        while (size > 1) {
            int i1 = indexOfMin(forest, size); 
            HuffNode a = forest[i1];
            forest[i1] = forest[size - 1];
            size--;

            int i2 = indexOfMin(forest, size);
            HuffNode b = forest[i2];
            forest[i2] = forest[size - 1];
            size--;

            HuffNode parent = new HuffNode('\0', a.freq + b.freq, nextOrder++);
            parent.left = a;
            parent.right = b;
            forest[size++] = parent;

            System.out.println("Step " + step + ": left(0)=" + label(a) + " (freq " + a.freq
                    + ", #" + a.order + ")  right(1)=" + label(b) + " (freq " + b.freq
                    + ", #" + b.order + ")  -> " + label(parent) + " (freq " + parent.freq
                    + ", #" + parent.order + ")  | trees left: " + size);
            step++;
        }
        root = (size == 1) ? forest[0] : null;
    }

    private int indexOfMin(HuffNode[] f, int size) {
        int best = 0;
        for (int i = 1; i < size; i++) {
            if (f[i].freq < f[best].freq
                    || (f[i].freq == f[best].freq && f[i].order < f[best].order)) {
                best = i;
            }
        }
        return best;
    }

    private String label(HuffNode n) {
        return n.isLeaf() ? String.valueOf(n.symbol) : "N" + n.order;
    }

   
    private void assignCodes(HuffNode n, String path) {
        if (n == null) return;
        if (n.isLeaf()) {
            codes[SYMBOLS.indexOf(n.symbol)] = path.isEmpty() ? "0" : path;
            return;
        }
        assignCodes(n.left, path + "0");
        assignCodes(n.right, path + "1");
    }

   
    private String encode(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            sb.append(codes[SYMBOLS.indexOf(s.charAt(i))]);
        }
        return sb.toString();
    }

    
    private String decode(String bits) {
        if (root == null) return bits.isEmpty() ? "" : null;

        StringBuilder out = new StringBuilder();

        if (root.isLeaf()) {
            for (int i = 0; i < bits.length(); i++) {
                if (bits.charAt(i) != '0') return null;
                out.append(root.symbol);
            }
            return out.toString();
        }

        HuffNode cur = root;
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            if (c == '0') cur = cur.left;
            else if (c == '1') cur = cur.right;
            else return null;
            if (cur.isLeaf()) {
                out.append(cur.symbol);
                cur = root;
            }
        }
        return (cur == root) ? out.toString() : null;         
    }

    private void testExtra(String bits) {
        if (bits == null) return;
        String d = decode(bits.trim());
        System.out.println("Extra decode test on \"" + bits + "\": "
                + (d == null ? "REJECTED "
                             : "decoded -> " + (d.isEmpty() ? "(empty)" : d)));
    }


    private void printFrequencies() {
        System.out.println("--- Frequencies ---");
        for (int i = 0; i < 6; i++) {
            if (freq[i] > 0) System.out.println("  " + SYMBOLS.charAt(i) + " : " + freq[i]);
        }
    }

    private void printTree(HuffNode n, String indent, String edge) {
        if (n == null) return;
        String name = n.isLeaf() ? n.symbol + "(" + n.freq + ")"
                                 : "N" + n.order + "(" + n.freq + ")";
        System.out.println(indent + edge + name);
        printTree(n.left, indent + "    ", "0-- ");
        printTree(n.right, indent + "    ", "1-- ");
    }

    private void printCodeTable() {
        System.out.println("--- Code table ---");
        for (int i = 0; i < 6; i++) {
            if (freq[i] > 0) {
                System.out.println("  " + SYMBOLS.charAt(i) + " (freq " + freq[i] + ") -> " + codes[i]);
            }
        }
    }

    private String shorten(String s) {
        return s.length() <= 200 ? s : s.substring(0, 200) + "... (" + s.length() + " chars)";
    }
}

