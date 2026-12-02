import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE =
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        return new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private int filteredCount;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
            this.filteredCount = sheet.size() - 1; // Exclude header
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                newSheet.add(newRow);
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            newSheet.add(sheet.get(0)); // Add header
            for (int i = 1; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                if (row.size() > columnIndex && value.equals(row.get(columnIndex))) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            this.filteredCount = newSheet.size() - 1; // Exclude header
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>();
            newSheet.add(sheet.get(0)); // Add header
            for (int i = 1; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            this.filteredCount = newSheet.size() - 1; // Exclude header
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            List<List<String>> sortedSheet = new ArrayList<>(sheet);
            Comparator<List<String>> comparator = Comparator.comparing(row -> row.get(columnIndex));
            sortedSheet.subList(1, sortedSheet.size()).sort(comparator);
            this.sheet = sortedSheet;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = 0.0;
            if (sumConfigured) {
                for (int i = 1; i < sheet.size(); i++) {
                    List<String> row = sheet.get(i);
                    if (row.size() > sumColumnIndex) {
                        try {
                            aggregateSum += Double.parseDouble(row.get(sumColumnIndex));
                        } catch (NumberFormatException e) {
                            // Ignore non-parseable values
                        }
                    }
                }
            }
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",");
                    sheet.add(Arrays.asList(cells));
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV;
        }
    }
}