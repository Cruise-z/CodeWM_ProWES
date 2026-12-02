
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
            if (isSumConfigured) {
                double aggregateSum = sumColumn(sheet, sumColumnIndex);
                result = new PipelineResult(sheet, aggregateSum);
            } else {
                result = new PipelineResult(sheet, 0.0);
            }
            return result;
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsed = new ArrayList<>();
            for (String line : csvText.split("\\r?\\n")) {
                parsed.add(Arrays.asList(line.split(",")));
            }
            if (!parsed.isEmpty()) {
                while (parsed.get(parsed.size() - 1).isEmpty()) {
                    parsed.remove(parsed.size() - 1);
                }
            }
            return parsed;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                sb.append(String.join(",", row));
                sb.append("\n");
            }
            sb.setLength(sb.length() - 1); // remove the trailing newline
            return sb.toString();
        }

        private static List<List<String>> selectColumn(List<List<String>> sheet, int index) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (index >= 0 && index < row.size()) {
                    result.add(Arrays.asList(row.get(index)));
                }
            }
            return result;
        }

        private static List<List<String>> filterBy(List<List<String>> sheet, int columnIndex, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (indexValid(row, columnIndex) && row.get(columnIndex).equals(value)) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> filterNonEmptyBy(List<List<String>> sheet, int columnIndex) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (indexValid(row, columnIndex) && !row.get(columnIndex).equals("")) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> sortByColumn(List<List<String>> sheet, int columnIndex) {
            Collections.sort(sheet, (a, b) -> safeGet(a, columnIndex).compareTo(safeGet(b, columnIndex)));
            return sheet;
        }

        private static double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(safeGet(row, columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }

        private static String safeGet(List<String> row, int index) {
            if (indexValid(row, index)) {
                return row.get(index);
            } else {
                return "";
            }
        }

        private static boolean indexValid(List<String> row, int index) {
            return index >= 0 && index < row.size();
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        PipelineResult(List<List<String>> resultSheet, double aggregateSum) {
            this.filteredCount = resultSheet.size() - 1; // subtract header row
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(resultSheet.subList(1, resultSheet.size()));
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