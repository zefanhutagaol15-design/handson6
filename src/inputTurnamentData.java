import java.util.*;

class inputTurnamentData {

    static Scanner scanner = new Scanner(System.in);

    public static void inputTurnamentData() {
        int jumlahTim;

        // Meminta input jumlah tim dengan validasi
        while (true) {
            System.out.print("Masukkan jumlah tim (3-10): ");
            jumlahTim = scanner.nextInt();
            if (jumlahTim >= 3 && jumlahTim <= 10) break;
            System.out.println("Jumlah tim harus antara 3 hingga 10.");
        }

        // Menyimpan nama tim dan skor
        ArrayList<String> namaTim = new ArrayList<>();
        ArrayList<ArrayList<Integer>> skorTim = new ArrayList<>();

        // Input nama dan skor setiap tim
        for (int i = 0; i < jumlahTim; i++) {
            scanner.nextLine(); // membersihkan newline
            System.out.print("Masukkan nama tim ke-" + (i + 1) + ": ");
            String nama = scanner.nextLine();
            namaTim.add(nama);

            ArrayList<Integer> skor = new ArrayList<>();

            System.out.println("Masukkan 5 skor untuk tim " + nama + " (0-100):");
            for (int j = 0; j < 5; j++) {
                int nilai;
                while (true) {
                    System.out.print("  Skor ke-" + (j + 1) + ": ");
                    nilai = scanner.nextInt();
                    if (nilai >= 0 && nilai <= 100) break;
                    System.out.println("  Skor harus antara 0 hingga 100.");
                }
                skor.add(nilai);
            }

            skorTim.add(skor);
        }

        // Tampilkan data yang berhasil diinput
        System.out.println("\n=== DATA TURNAMEN ===");
        for (int i = 0; i < jumlahTim; i++) {
            System.out.println("Tim: " + namaTim.get(i));
            System.out.println("Skor: " + skorTim.get(i));
        }

        // Buat statistik dan ranking
        buatStatistikDanRanking(namaTim, skorTim);
    }

    public static void buatStatistikDanRanking(ArrayList<String> namaTim, ArrayList<ArrayList<Integer>> skorTim) {
        int jumlahTim = namaTim.size();
        ArrayList<Double> rataRata = new ArrayList<>();

        for (ArrayList<Integer> skor : skorTim) {
            double total = 0;
            for (int s : skor) total += s;
            rataRata.add(total / skor.size());
        }

        // Buat ranking berdasarkan rata-rata tertinggi
        ArrayList<Integer> indexRanking = new ArrayList<>();
        for (int i = 0; i < jumlahTim; i++) indexRanking.add(i);

        // Sorting ranking berdasarkan nilai rata-rata tertinggi
        indexRanking.sort((a, b) -> Double.compare(rataRata.get(b), rataRata.get(a)));

        // Tampilkan ranking
        System.out.println("\n=== RANKING ===");
        for (int i = 0; i < jumlahTim; i++) {
            int idx = indexRanking.get(i);
            System.out.printf("%d. %s - Rata-rata: %.2f\n", i + 1, namaTim.get(idx), rataRata.get(idx));
        }

        // Special Reward: Skor sempurna
        System.out.println("\n=== REWARD SPESIAL ===");
        boolean adaReward = false;
        for (int i = 0; i < jumlahTim; i++) {
            for (int skor : skorTim.get(i)) {
                if (skor == 100) {
                    System.out.println("- Tim " + namaTim.get(i) + " mendapat skor sempurna!");
                    adaReward = true;
                    break;
                }
            }
        }
        if (!adaReward) {
            System.out.println("Tidak ada tim dengan skor sempurna.");
        }
    }

    // Untuk menjalankan program
    public static void main(String[] args) {
        inputTurnamentData();
    }
}
