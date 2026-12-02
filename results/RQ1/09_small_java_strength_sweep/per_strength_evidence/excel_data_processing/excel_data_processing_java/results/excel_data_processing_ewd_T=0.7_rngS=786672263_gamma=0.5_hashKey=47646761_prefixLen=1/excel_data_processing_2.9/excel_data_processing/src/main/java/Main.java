
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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

    static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < rows.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < rows.get(i).size()) {
                        newRow.add(rows.get(i).get(index));
                    }
                }
                rows.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            for (int i = rows.size() - 1; i > 0; i--) { // Skip header
                if (!value.equals(rows.get(i).get(columnIndex))) {
                    rows.remove((int)i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = rows.size() - 1; i > 0; i--) { // Skip header
                if ("".equals(rows.get(i).get(columnIndex))) {
                    rows.remove((int)i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows.subList(1, rows.size()), new Comparator<List<String>>() {
                public int compare(List<String> r1, List<String> r2) {
                    return r1.get(columnIndex).compareTo(r2.get(columnIndex));
                }
            });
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
                for (int i = 1; i < rows.size(); i++) { // Skip header
                    try {
                        aggregateSum += Double.parseDouble(rows.get(i).get(sumColumnIndex));
                    } catch (NumberFormatException ignored) {}
                }
            }
            int filteredCount = rows.size() - 1; // Subtract header
            String csvExport = exportCSV();
            return new PipelineResult(filteredCount, aggregateSum, csvExport);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : csvText.trim().split("\r?\n")) {
                parsedRows.add(Arrays.asList(line.split(",", -1))); // -1 to preserve empty strings
            }
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1); // Drop trailing empty line
            }
            return parsedRows;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                for (int j = 0; j < rows.get(i).size(); j++) {
                    sb.append(rows.get(i).get(j));
                    if (j < rows.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvExport;

        public PipelineResult(int filteredCount, double aggregateSum, String csvExport) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvExport = csvExport;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }
}