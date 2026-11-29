import java.io.*;
import java.util.ArrayList;


class SimpleDataCalculator {
    private static ArrayList<String> getColumn(ArrayList<String> csvFile, int columnNumber) {
        ArrayList<String> column = new ArrayList<>();
        for (String line : csvFile) {
            column.add(line.split(",")[columnNumber]);
        }
        return column;
    }

    private static int count(ArrayList<String> csvFile, int columnNumber, String type, int beginning, int end) {
        int count = 0;
        ArrayList<String> column = getColumn(csvFile, columnNumber);
        for (int i = beginning; i < end; i++) {
            String value = column.get(i);
            if (type.equals("N/A") || value.equals(type)) {
                count++;
            }
        }
        return count;
    }

    //java doesn't support default parameters, so we're method overloading
    private static int count(ArrayList<String> csvFile, int columnNumber, String type) {
        return count(csvFile, columnNumber, type, 0, csvFile.size());
    }

    private static int count(ArrayList<String> csvFile, int columnNumber) {
        return count(csvFile, columnNumber, "N/A", 0, csvFile.size());
    }

    public static void main(String[] args) {
        String statTable = args[0];
        ArrayList<String> csvFile = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(statTable))) {
            String line = "";
            while ((line = br.readLine()) != null) {
                if (line.split(",")[0].equals("Trial Number")) {
                    continue;
                }
                csvFile.add(line);
                
            }
        } catch (Exception e) {

        }
        if (csvFile.isEmpty()) {
            IO.println("There is no data!");
            return;
        }

        int totalPlays = count(csvFile, 1);
        int menaceWins = count(csvFile, 1, "X");
        int menaceTies = count(csvFile, 1, "T");
        int menaceLoss = count(csvFile, 1, "O");
        int[] firstPlacement = {
            count(csvFile, 2, "1"),
            count(csvFile, 2, "2"),
            count(csvFile, 2, "3"),
            count(csvFile, 2, "4"),
            count(csvFile, 2, "5"),
            count(csvFile, 2, "6"),
            count(csvFile, 2, "7"),
            count(csvFile, 2, "8"),
            count(csvFile, 2, "9")
        };


        System.out.println("Statistics (out of %s games):".formatted(totalPlays));
        System.out.println("MENACE won %s times for a %.2f%% winrate".formatted(menaceWins, (double) menaceWins / (double) totalPlays * 100.0));
        System.out.println("MENACE tied %s times for a %.2f%% tierate".formatted(menaceTies, (double) menaceTies / (double) totalPlays * 100.0));
        System.out.println("MENACE lost %s times for a %.2f%% loserate".formatted(menaceLoss, (double) menaceLoss / (double) totalPlays * 100.0));
        System.out.println();
        System.out.println("Below is the frequency of menace's starting positions:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("%6.2f%% ".formatted((double) firstPlacement[i * 3 + j] / (double) totalPlays * 100.0));
                if (j == 2) {
                    System.out.println();
                }
            }
        }
        System.out.println();
        System.out.println("Here is a bucketized percent rate:");
        System.out.println("(Note: calculated as (wins + ties) / total))");
        System.out.println("Additionally, ideal trend is that it should theoretically reach to 100% assuming menace's opponent plays optimally");
        System.out.println("Slight percentage fluctuations can occur");
        System.out.println();

        int bucketSize = (int) Math.ceil(((double) csvFile.size() / 10.0));
        int iterations = (int) Math.ceil((double) csvFile.size() / (double) bucketSize);

        ArrayList<String> value = getColumn(csvFile, 3);
        for (int i = 0; i < iterations; i++) {
            int step = i * bucketSize;
            int endpoint = i == iterations - 1 ? csvFile.size(): step + bucketSize;
            totalPlays = count(csvFile, 1, "N/A", step, endpoint);
            menaceWins = count(csvFile, 1, "X", step, endpoint);
            menaceTies = count(csvFile, 1, "T", step, endpoint);
            menaceLoss = count(csvFile, 1, "O", step, endpoint);
            double avgTurnLength = 0.0;

            for (int j = step; j < endpoint; j++) {
                avgTurnLength += Double.parseDouble(value.get(j));
            }
            avgTurnLength /= (endpoint - step);

            System.out.println("Games %d-%d:".formatted(step + 1, endpoint));
            System.out.println("\tWinrate: %.2f%%".formatted((double) menaceWins / totalPlays * 100.0));
            System.out.println("\tTierate: %.2f%%".formatted((double) menaceTies / totalPlays * 100.0));
            System.out.println("\tLoserate: %.2f%%".formatted((double) menaceLoss / totalPlays * 100.0));
            System.out.println("\tAverage turn length: %.1f".formatted(avgTurnLength));
        }
        System.out.println();
    }
}