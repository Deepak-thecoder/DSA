package Stack;

//3[a2[c]] => accaccacc
//3[a] => aaa

public class DecodeString {
    public static String decodeString(String s) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                int count = 0;
                while (Character.isDigit(s.charAt(i))) {
                    count = count * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i++; // skip '['
                StringBuilder temp = new StringBuilder();
                int openBrackets = 1;
                while (openBrackets > 0) {
                    if (s.charAt(i) == '[') openBrackets++;
                    else if (s.charAt(i) == ']') openBrackets--;
                    if (openBrackets > 0) temp.append(s.charAt(i));
                    i++;
                }
                String decodedString = decodeString(temp.toString());
                for (int j = 0; j < count; j++) {
                    result.append(decodedString);
                }
            } else {
                result.append(s.charAt(i));
                i++;
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        System.out.println(decodeString("3[a2[c]]")); // Output: accaccacc
        System.out.println(decodeString("3[a]")); // Output: aaa
    }
}
