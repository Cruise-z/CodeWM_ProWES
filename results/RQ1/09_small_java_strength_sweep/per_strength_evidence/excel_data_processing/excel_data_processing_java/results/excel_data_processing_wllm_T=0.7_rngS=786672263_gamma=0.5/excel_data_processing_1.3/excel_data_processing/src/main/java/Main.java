import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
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
        Pipeline pipeline = new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumns.add(newRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(columnIndex));
                    this.aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            List<List<String>> snapshot = new ArrayList<>(sheet);
            return new PipelineResult(snapshot, sheet.size(), sumConfigured ? aggregateSum : 0.0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rowsSnapshot;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rowsSnapshot, int filteredCount, double aggregateSum) {
            this.rowsSnapshot = rowsSnapshot;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rowsSnapshot) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (!rowsSnapshot.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove the last newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                sheet.add(Arrays.asList(line.split(",")));
            }
        }
        return sheet;
    }
}