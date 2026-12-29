public class StringHashing {
    
    int sumAscii(String s, int m) {
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int code = s.charAt(i);
            sum = sum + code;
        }
        return sum % m;
    }

    int polynomial(String s, int m) {
        int h = 0;

        for (int i = 0; i < s.length(); i++) {
            int code = s.charAt(i);
            h = (h * 31 + code) % m;
        }
        return h;
    }
}
