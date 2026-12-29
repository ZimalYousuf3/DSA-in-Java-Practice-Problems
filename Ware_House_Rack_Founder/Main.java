public class Main {
    public static void main(String[] args) {
        HashFunctions h = new HashFunctions();

        int [] codes = { 2468, 1357, 8642, 7531 };

        System.out.println("Codes  | Division | Mid-Square | Folding");

        for (int i = 0; i < codes.length; i++){
            int k = codes[i];
            int fold = h.folding(k);

            System.out.print(k + "\t\t" + h.division(k, 11) + "\t" + h.midSquare(k) + "\t" );

            if (fold < 10) {
                System.out.print("0" + fold);
            }
            else {
                System.out.print(fold);
            }

            System.out.println();
        }

        StringHashing sh = new StringHashing();
        String [] names = { "list", "slit", "silt", "cart", "code" };

        System.out.println("\nNames  | Sum of ASCII | Polynomial");

        for (int i = 0; i < names.length; i++){
            String s = names[i];

            System.out.print(s + "\t\t" + sh.sumAscii(s, 11) + "\t" + sh.polynomial(s, 13) + "\t" );

            System.out.println();
        }
        System.out.println();

        OpenAddressing a = new OpenAddressing(11);

        a.insert(23);
        a.insert(34);
        a.insert(45);
        a.insert(11);
        a.insert(56);
        a.insert(12);

        a.display();

        a.search(56);
        a.search(67);

        a.loadFactor();
    }
}
