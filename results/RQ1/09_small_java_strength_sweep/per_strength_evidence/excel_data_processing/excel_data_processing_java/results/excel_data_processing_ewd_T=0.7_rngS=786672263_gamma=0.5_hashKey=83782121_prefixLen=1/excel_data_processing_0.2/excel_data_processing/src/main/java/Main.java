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

    public static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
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
            this.rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    if (columnIndex < row1.size() && columnIndex < row2.size()) {
                        return row1.get(columnIndex).compareTo(row2.get(columnIndex));
                    } else if (columnIndex < row1.size()) {
                        return -1;
                    } else {
                        return 1;
                    }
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
                for (List<String> row : rows) {
                    try {
                        if (row.size() > sumColumnIndex) {
                            aggregateSum += Double.parseDouble(row.get(sumColumnIndex));
                        }
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return new PipelineResult(rows, aggregateSum);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rowsSnapshot;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rowsSnapshot, double aggregateSum) {
            this.rowsSnapshot = rowsSnapshot;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rowsSnapshot.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rowsSnapshot) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (!rowsSnapshot.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove the last newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csvText.split("\\r?\\n");
        for (String line : lines) {
            rows.add(Arrays.asList(line.split(",", -1)));
        }
        if (!rows.isEmpty() && rows.get(rows.size() - 1).isEmpty()) {
            rows.remove(rows.size() - 1); // Drop trailing empty line if present
        }
        return rows;
    }
}