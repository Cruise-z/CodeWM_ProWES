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
            rows.removeIf(row -> !value.equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> "".equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? sumColumn(sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    sum += Double.parseDouble(getCellValue(row, columnIndex));
                } catch (NumberFormatException ignored) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private static String getCellValue(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> rows = new ArrayList<>();
            String[] lines = csvText.trim().split("\r?\n");
            for (int i = 0; i < lines.length; i++) {
                if (i == lines.length - 1 && lines[i].isEmpty()) {
                    continue; // Drop trailing empty line(s)
                }
                rows.add(Arrays.asList(lines[i].split(",")));
            }
            return rows;
        }

        private static String exportCSV(List<List<String>> rows) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                for (int j = 0; j < rows.get(i).size(); j++) {
                    sb.append(rows.get(i).get(j));
                    if (j < rows.get(i).size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    static class PipelineResult {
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