public class L1844_Replace_All_Digits_with_Characters {
    // Using StringBuilder
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for(int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                char prev = sb.charAt(i - 1);
                sb.append((char)(prev + (ch - '0')));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
