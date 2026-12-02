
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
        // Run a deterministic in-memory demo pipeline and print results
        PipelineResult result = demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // Construct a pipeline with the demo CSV data and run the defined sequence
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    static class Pipeline {
        private List<List<String>> sheet;
        private boolean isSumConfigured;
        private int sumColumnIndex;
        private boolean isSorted;
        private boolean isFiltered;
        private boolean isColumnsSelected;
        private boolean isSumComputed;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.isSumConfigured = false;
            this.sumColumnIndex = -1;
            this.isSorted = false;
            this.isFiltered = false;
            this.isColumnsSelected = false;
            this.isSumComputed = false;
        }

        public Pipeline selectColumns(int... indices) {
            if (!isColumnsSelected || isFiltered || isSorted || isSumComputed) {
                throw new IllegalStateException("selectColumns can be called only at the start of the pipeline.");
            }
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : this.sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                newSheet.add(newRow);
            }
            this.sheet = newSheet;
            this.isColumnsSelected = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (!isColumnsSelected || isSorted || isSumComputed) {
                throw new IllegalStateException("filterEquals can be called only after selectColumns and before sortBy and aggregateSum.");
            }
            this.sheet = this.sheet.stream()
                    .filter(row -> (columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "").equals(value))
                    .toList();
            this.isFiltered = true;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (!isColumnsSelected || isSorted || isSumComputed) {
                throw new IllegalStateException("filterNonEmpty can be called only after selectColumns and before sortBy and aggregateSum.");
            }
            this.sheet = this.sheet.stream()
                    .filter(row -> (columnIndex >= 0 && columnIndex < row.size() ? !row.get(columnIndex).isEmpty() : true))
                    .toList();
            this.isFiltered = true;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (!isColumnsSelected || isSumComputed) {
                throw new IllegalStateException("sortBy can be called only after selectColumns and before aggregateSum.");
            }
            Collections.sort(this.sheet, (a, b) ->
                    ((columnIndex >= 0 && columnIndex < a.size() ? a.get(columnIndex) : "").compareToIgnoreCase(
                            columnIndex >= 0 && columnIndex < b.size() ? b.get(columnIndex) : "")));
            this.isSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (!isColumnsSelected || isSumComputed) {
                throw new IllegalStateException("aggregateSum can be called only after selectColumns.");
            }
            this.isSumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (!isColumnsSelected || (isSumConfigured && !isSorted)) {
                throw new IllegalStateException("Pipeline steps must be executed in order: selectColumns -> filtering -> stable sort (if needed) -> compute aggregate (if configured).");
            }
            int filteredCount = this.sheet.size();
            double aggregateSum = isSumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        List<List<String>> parsedCSV = new ArrayList<>();
        for (String line : lines) {
            parsedCSV.add(Arrays.asList(line.split(",", -1))); // Use -1 to preserve empty cells between commas
        }
        return parsedCSV;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                csvBuilder.append(row.get(i));
                if (i != row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            csvBuilder.append("\n");
        }
        return csvBuilder.length() > 0 ? csvBuilder.substring(0, csvBuilder.length() - 1) : "";
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                double value = Double.parseDouble(row.get(col));
                sum += value;
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }

    interface Sheet extends List<List<String>> {
    }
}