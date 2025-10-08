import java.util.*;

class TurnamenSkor {
    static Scanner input = new Scanner(System.in);
    static ArrayList<String> teamNames = new ArrayList<>();
    static ArrayList<ArrayList<Integer>> teamScores = new ArrayList<>();

    public static void main(String[] args) {
        inputTurnamentData();

        System.out.println("\n=== Statistik Tim ===");
        for (int i = 0; i < teamNames.size(); i++) {
            String team = teamNames.get(i);
            ArrayList<Integer> scores = teamScores.get(i);
            double[] scoreArray = scores.stream().mapToDouble(Integer::doubleValue).toArray();
            System.out.println(calculateTeamStats(team, scoreArray));
        }

        System.out.println("\n=== Peringkat & Pemenang ===");
        determineWinners();

        System.out.println("\n=== Penghargaan Khusus ===");
        specialAwards();

        System.out.println("\n=== Prediksi Skor Berikutnya ===");
        for (int i = 0; i < teamNames.size(); i++) {
            String team = teamNames.get(i);
            double[] scoreArray = teamScores.get(i).stream().mapToDouble(Integer::doubleValue).toArray();
            double prediction = predictNextScore(scoreArray);
            System.out.printf("Prediksi skor selanjutnya untuk %s: %.2f\n", team, prediction);
        }
    }

    // A. Input Data Turnamen
    public static void inputTurnamentData() {
        int numTeams;

        while (true) {
            System.out.print("Masukkan jumlah tim (3-10): ");
            numTeams = input.nextInt();
            if (numTeams >= 3 && numTeams <= 10) break;
            System.out.println("Jumlah tim harus antara 3 hingga 10!");
        }

        input.nextLine(); // clear buffer

        for (int i = 0; i < numTeams; i++) {
            System.out.print("Masukkan nama tim ke-" + (i + 1) + ": ");
            String name = input.nextLine();
            teamNames.add(name);

            ArrayList<Integer> scores = new ArrayList<>();
            System.out.println("Masukkan 5 skor pertandingan untuk " + name + " (0-100):");

            for (int j = 0; j < 5; j++) {
                int score;
                while (true) {
                    System.out.print("Skor ke-" + (j + 1) + ": ");
                    score = input.nextInt();
                    if (score >= 0 && score <= 100) break;
                    System.out.println("Skor harus antara 0 hingga 100!");
                }
                scores.add(score);
            }
            input.nextLine(); // clear buffer
            teamScores.add(scores);
        }
    }

    // B. Analisis Statistik Tim
    public static String calculateTeamStats(String teamName, double[] scores) {
        double total = 0;
        double max = scores[0];
        double min = scores[0];

        for (double score : scores) {
            total += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }

        double avg = total / scores.length;
        double range = max - min;

        String performance = "";
        if (avg >= 85) performance = "OUTSTANDING";
        else if (avg >= 70) performance = "EXCELLENT";
        else if (avg >= 60) performance = "GOOD";
        else performance = "NEEDS IMPROVEMENT";

        String consistency = "";
        if (range <= 15) consistency = "HIGHLY CONSISTENT";
        else if (range <= 30) consistency = "CONSISTENT";
        else consistency = "INCONSISTENT";

        return String.format("Tim: %s\nRata-rata: %.2f\nTertinggi: %.0f\nTerendah: %.0f\nPerforma: %s\nKonsistensi: %s\n",
                teamName, avg, max, min, performance, consistency);
    }

    // C. Penentuan Pemenang & Ranking
    public static void determineWinners() {
        class TeamData {
            String name;
            int total;
            double avg;

            TeamData(String name, int total, double avg) {
                this.name = name;
                this.total = total;
                this.avg = avg;
            }
        }

        ArrayList<TeamData> teams = new ArrayList<>();

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Integer> scores = teamScores.get(i);
            int sum = scores.stream().mapToInt(Integer::intValue).sum();
            double avg = sum / 5.0;
            teams.add(new TeamData(teamNames.get(i), sum, avg));
        }

        teams.sort((a, b) -> Integer.compare(b.total, a.total));

        String[] medals = {"🥇 Champion", "🥈 Runner Up", "🥉 Third Place"};
        for (int i = 0; i < Math.min(3, teams.size()); i++) {
            TeamData t = teams.get(i);
            System.out.printf("%s: %s - Total: %d - Average: %.2f\n", medals[i], t.name, t.total, t.avg);
        }
    }

    // D. Penghargaan Khusus
    public static void specialAwards() {
        String mostImproved = "";
        int biggestImprovement = 0;

        String comebackKing = "";
        int comebackScore = -1;

        String consistencyMaster = "";
        double minRange = Double.MAX_VALUE;

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Integer> scores = teamScores.get(i);
            int improvement = scores.get(4) - scores.get(0);
            if (improvement > biggestImprovement) {
                biggestImprovement = improvement;
                mostImproved = teamNames.get(i);
            }

            int firstThreeMin = Math.min(scores.get(0), Math.min(scores.get(1), scores.get(2)));
            int lastTwoMax = Math.max(scores.get(3), scores.get(4));
            if (firstThreeMin < lastTwoMax) {
                int diff = lastTwoMax - firstThreeMin;
                if (diff > comebackScore) {
                    comebackScore = diff;
                    comebackKing = teamNames.get(i);
                }
            }

            int max = Collections.max(scores);
            int min = Collections.min(scores);
            double range = max - min;
            if (range < minRange) {
                minRange = range;
                consistencyMaster = teamNames.get(i);
            }
        }

        System.out.println("🏆 Most Improved Team: " + mostImproved + " (+ " + biggestImprovement + ")");
        System.out.println("🔥 Comeback King: " + comebackKing);
        System.out.println("🎯 Consistency Master: " + consistencyMaster + " (Range: " + minRange + ")");
    }

    // E. BONUS: Prediksi Skor Berikutnya
    public static double predictNextScore(double[] scores) {
        double totalChange = 0;
        for (int i = 1; i < scores.length; i++) {
            totalChange += (scores[i] - scores[i - 1]);
        }

        double avgChange = totalChange / (scores.length - 1);
        double prediction = scores[scores.length - 1] + avgChange;

        if (prediction < 0) return 0;
        if (prediction > 100) return 100;

        return Math.round(prediction * 100.0) / 100.0;
    }
}
