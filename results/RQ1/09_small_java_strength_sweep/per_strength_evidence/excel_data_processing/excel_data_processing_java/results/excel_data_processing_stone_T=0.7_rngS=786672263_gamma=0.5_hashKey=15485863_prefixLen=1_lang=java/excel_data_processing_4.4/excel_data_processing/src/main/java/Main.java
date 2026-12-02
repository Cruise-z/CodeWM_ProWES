import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String demoCsvFixture =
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
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<Integer> indicesList = Arrays.asList(Arrays.stream(indices).boxed().toArray(Integer[]::new));
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> newRow = new ArrayList<>();
                for (Integer index : indicesList) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedRows.add(newRow);
            }
            rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? sumColumn(sumColumnIndex) : 0.0;
            String exportCsv = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private double sumColumn(int col) {
            double sum = 0.0;
            for (List<String> row : rows) {
                if (col >= 0 && col < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(col));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }

        private String exportCSV(List<List<String>> sheet) {
            List<String> lines = new ArrayList<>();
            for (List<String> row : sheet) {
                lines.add(String.join(",", row));
            }
            return String.join("\n", lines);
        }

        private List<List<String>> parseCSV(String csv) {
            List<List<String>> rows = new ArrayList<>();
            String[] lines = csv.split("(?:\\r?\\n)+");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",", -1);
                    rows.add(Arrays.asList(cells));
                }
            }
            return rows;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCsv = exportCsv;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCsv;
        }
    }
}