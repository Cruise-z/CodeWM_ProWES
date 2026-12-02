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
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedRows.add(selectedRow);
            }
            rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows.removeIf(row -> !value.equals(getCellValueSafely(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> "".equals(getCellValueSafely(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> getCellValueSafely(row, columnIndex)));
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
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private String getCellValueSafely(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    String cellValue = getCellValueSafely(row, columnIndex);
                    if (!cellValue.isEmpty()) {
                        sum += Double.parseDouble(cellValue);
                    }
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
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

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    parsedRows.add(Arrays.asList(line.split(",", -1)));
                }
            }
            // Drop only trailing empty line(s)
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1);
            }
            return parsedRows;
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