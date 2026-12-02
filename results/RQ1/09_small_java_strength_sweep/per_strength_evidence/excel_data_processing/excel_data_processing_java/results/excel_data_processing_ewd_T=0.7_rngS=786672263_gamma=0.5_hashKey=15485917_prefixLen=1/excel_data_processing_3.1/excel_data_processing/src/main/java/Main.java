import java.util.ArrayList;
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
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
        
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
            sumConfigured = false;
        }

        public Pipeline selectColumns(int... indices) {
            rows = selectColumns(rows, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows = filterEquals(rows, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows = filterNonEmpty(rows, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            rows = sortBy(rows, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumConfigured) {
                aggregateSum = sumColumn(rows, sumColumnIndex);
            }
            String exportCSV = exportCSV(rows);
            return new PipelineResult(exportCSV, rows.size(), aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\\r?\\n");
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : lines) {
                List<String> cells = List.of(line.split(",", -1));
                parsedRows.add(cells);
            }
            // Drop trailing empty lines if any
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1);
            }
            return parsedRows;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row)).append('\n');
            }
            if (csv.length() > 0) {
                csv.setLength(csv.length() - 1); // Remove the last newline
            }
            return csv.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedRows.add(newRow);
            }
            return selectedRows;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(col))) {
                    filteredRows.add(row);
                }
            }
            return filteredRows;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            return filteredRows;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(col)));
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parsable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final String exportCSV;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(String exportCSV, int filteredCount, double aggregateSum) {
            this.exportCSV = exportCSV;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }
    }
}