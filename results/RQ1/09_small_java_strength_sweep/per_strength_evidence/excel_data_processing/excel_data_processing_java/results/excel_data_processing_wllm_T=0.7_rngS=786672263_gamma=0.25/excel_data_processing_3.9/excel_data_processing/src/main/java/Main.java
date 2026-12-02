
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
            for (int index : indices) {
                sheet = selectColumn(sheet, index);
            }
            isColumnsSelected = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (!isColumnsSelected || isSorted || isSumComputed) {
                throw new IllegalStateException("filterEquals can be called only after selectColumns.");
            }
            sheet = filterBy(sheet, columnIndex, value);
            isFiltered = true;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (!isColumnsSelected || isSorted || isSumComputed) {
                throw new IllegalStateException("filterNonEmpty can be called only after selectColumns.");
            }
            sheet = filterNonEmptyBy(sheet, columnIndex);
            isFiltered = true;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (!isColumnsSelected || isSumComputed) {
                throw new IllegalStateException("sortBy can be called only after filters and selects.");
            }
            sheet = sortByColumn(sheet, columnIndex);
            isSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (!isColumnsSelected || isSorted || isSumComputed) {
                throw new IllegalStateException("aggregateSum must be the last stage of the pipeline.");
            }
            this.sumColumnIndex = columnIndex;
            this.isSumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            if (isColumnsSelected && isFiltered && isSorted && isSumComputed && isSumConfigured) {
                sheet = sortByColumn(sheet, sumColumnIndex);
            }
            PipelineResult result;
            try {
                result = new PipelineResult(sheet, isSumComputed ? sumColumn(sheet, sumColumnIndex) : 0.0);
            } finally {
                resetPipeline();
            }
            return result;
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsed = new ArrayList<>();
            for (String line : csvText.split("\r?\n")) {
                parsed.add(Arrays.asList(line.split(",", -1)));
            }
            if (!parsed.isEmpty()) {
                // Drop only trailing empty lines if any.
                while (parsed.get(parsed.size() - 1).isEmpty()) {
                    parsed.remove(parsed.size() - 1);
                }
            }
            return parsed;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csvContent = new StringBuilder();
            for (List<String> row : sheet) {
                csvContent.append(String.join(",", row));
                csvContent.append("\n");
            }
            if (!sheet.isEmpty()) {
                // Remove the trailing newline
                csvContent.setLength(csvContent.length() - 1);
            }
            return csvContent.toString();
        }

        private static List<List<String>> selectColumn(List<List<String>> sheet, int index) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (index >= 0 && index < row.size()) {
                    newSheet.add(Arrays.asList(row.get(index)));
                } else {
                    // If index is out of range, skip the row.
                }
            }
            return newSheet;
        }

        private static List<List<String>> filterBy(List<List<String>> sheet, int columnIndex, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                    newSheet.add(row);
                }
            }
            return newSheet;
        }

        private static List<List<String>> filterNonEmptyBy(List<List<String>> sheet, int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
                    newSheet.add(row);
                }
            }
            return newSheet;
        }

        private static List<List<String>> sortByColumn(List<List<String>> sheet, int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>(sheet);
            Collections.sort(newSheet, (o1, o2) ->
                    String.CASE_INSENSITIVE_ORDER.compare(o1.get(columnIndex), o2.get(columnIndex)));
            return newSheet;
        }

        private static double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private void resetPipeline() {
            this.sheet.clear();
            this.sheet = null;
            this.isSumComputed = this.isSumConfigured = this.isSorted =
                    this.isFiltered = this.isColumnsSelected = false;
            this.sumColumnIndex = -1;
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = Math.max(0, sheet.size() - 1); // subtract header
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet.subList(1, sheet.size())); // remove header before export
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