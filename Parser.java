public class Parser {
    public static int parsePositiveInt(String s) {
        if (s == null || s.isEmpty())
            return -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9')
                return -1;

        }

        try {
            int v = Integer.parseInt(s);
            return v > '0' ? v : -1;

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String[] tokenize(String line) {
        int count = 0;
        boolean inToken = false;
        for (int i = 0; i < line.length(); i++) {
            boolean space = Character.isWhitespace(line.charAt(i));
            if (!space && !inToken)
                count++;
            inToken = !space;

        }

        String[] tokens = new String[count];
        int idx = 0;
        StringBuilder cur = new StringBuilder();
        for (int i = 0; i <= line.length(); i++) {
            boolean end = (i == line.length()) || Character.isWhitespace((line.charAt(i)));
            if (end) {
                if (cur.length() > 0) {
                    tokens[idx++] = cur.toString();
                    cur.setLength(0);

                }

            } else {
                cur.append(line.charAt(i));

            }
        }
        return tokens;

    }
}