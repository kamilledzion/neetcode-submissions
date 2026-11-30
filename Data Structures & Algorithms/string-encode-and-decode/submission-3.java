class Solution {
    public String encode(List<String> strs) {
        if (strs.isEmpty()) {
            return "";
        }

        var encoded = new StringBuilder();

        for (String s : strs) {
            var prefixWithCount = getWithPrefix(s.length());

            encoded.append("*").append(prefixWithCount);
            encoded.append(s);
        }

        return encoded.toString();
    }

    private static String getWithPrefix(int s) {
        var prefixWithCount = "";

        if (s < 10) {
            prefixWithCount = "  %s".formatted(s);
        } else if (s < 100) {
            prefixWithCount = " %s".formatted(s);
        } else {
            prefixWithCount = "%s".formatted(s);
        }

        return prefixWithCount;
    }

    public List<String> decode(String str) {
        var decoded = new ArrayList<String>();
        var current = 0;

        while (current < str.length()) {
            var length = Integer.parseInt(str.substring(current + 1, current + 4).trim());
            var currentString = str.substring(current + 4, current + 4 + length);
            decoded.add(currentString);
            current = current + 4 + length;
        }

        return decoded;
    }
}
