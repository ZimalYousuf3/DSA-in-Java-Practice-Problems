public class HashFunctions {
    int division(int k, int m){
        return k % m;
    }

    int midSquare(int k) {
        int square = k * k;
        String s = String.valueOf(square);
        int mid = s.length() / 2;
        String middle = s.substring(mid - 1, mid + 1);
        int value = Integer.parseInt(middle);
        return value;
    }

    int folding(int k){
        int sum = 0;

        while (k > 0) {
            int lastTwo = k % 100;
            sum = lastTwo + sum;
            k = k / 100;
        }
        return sum % 100;
    }
}