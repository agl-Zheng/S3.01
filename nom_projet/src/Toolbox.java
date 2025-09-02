package nom_projet.src;

public class Toolbox {


    //scanner pour read csv et mettre dans list, readCSV(mettre depuis groupe-12 chemin vers csv) utiliser délimiteurs ';' 
    public static java.util.List<String[]> readCSV(String filePath) throws java.io.IOException {
        java.util.List<String[]> data = new java.util.ArrayList<>();

        try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(";");
                data.add(values);
            }
        } 
        return data;
    }

        public static void print(String text) {
            for (char c : text.toCharArray()) {
                System.out.print(c);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println();
        }


}
