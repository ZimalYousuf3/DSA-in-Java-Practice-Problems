public class OpenAddressing {
    int m;
    int n;
    int [] table;

    OpenAddressing(int m) {
        this.m = m;
        this.n = 0;

        table = new int[m];
        for (int i = 0; i < m; i++) {
            table[i] = -1;
        }
    }

    void insert(int key) {
        for (int i = 0; i < m ; i++) {
            int index = (key % m + i) % m;

            if (table[index] == -1) {
                table[index] = key;
                n++;

                System.out.println("Insert " + key + " -> index " + index + " " + probes(i+1));
                return;
            }
        }
        System.out.println("Table is full!");
        return;
    }

    void search (int key) {
        int count = 0;
        for (int i = 0; i < m ; i++) {
            int index = (key % m + i) % m;
            count++;

            if (table[index] == key) {
                System.out.println("\nSearch " + key + " found at index " + index + " " + probes(count));
                return;
            }

            if (table[index] == -1) break;
        }
        System.out.println("Search value not found.");
        return;
    }

    String probes(int count) {
        if (count == 1) {
            return "(1 probe)";
        }
        return ("(" + (count + 1) + " probes)");
    }

    void display () {
        System.out.print("Table: [ " );
        for (int i = 0; i < m ; i++) {
            if (table[i] == -1){
                System.out.print(" - ");
            } else {
                System.out.print(table[i]);
            }

            if (i < m-1) {
                System.out.print(", ");
            }
        }
        System.out.print(" ] ");
        return;
    }

    void loadFactor(){
        double a = (double) n / m ;
        a = Math.round(a * 100) / 100.0;

        System.out.println("Load factor = " + n + " / " + m + " = " + a);
        return;
    }
}
