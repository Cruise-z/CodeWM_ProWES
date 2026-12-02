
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
        private double aggregateSum = 0.0;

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
            rows.removeIf(row -> !(columnIndex < row.size()) || !value.equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> !(columnIndex < row.size()) || "".equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                public int compare(List<String> r1, List<String> r2) {
                    String value1 = columnIndex < r1.size() ? r1.get(columnIndex) : "";
                    String value2 = columnIndex < r2.size() ? r2.get(columnIndex) : "";
                    return value1.compareTo(value2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            aggregateSum = 0.0;
            for (List<String> row : rows) {
                if (columnIndex < row.size()) {
                    String cell = row.get(columnIndex);
                    try {
                        double value = Double.parseDouble(cell);
                        aggregateSum += value;
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            String exportCSV = exportCSV(rows);
            double sumResult = sumConfigured ? aggregateSum : 0.0;
            sumConfigured = false;
            aggregateSum = 0.0;
            return new PipelineResult(filteredCount, sumResult, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.trim().split("\r?\n");
            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];
                if (!(line.isEmpty() && i == lines.length - 1)) {
                    String[] cells = line.split(",", -1);
                    parsedRows.add(Arrays.asList(cells));
                }
            }
            return parsedRows;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) sb.append(',');
                }
                if (i < sheet.size() - 1) sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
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