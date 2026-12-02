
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
        private boolean isSumAggregatable;
        private int aggregateColIndex;
        private boolean isSorted;
        private boolean isFiltered;
        private boolean isColumnsSelected;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.isSumAggregatable = false;
            this.aggregateColIndex = -1;
            this.isSorted = false;
            this.isFiltered = false;
            this.isColumnsSelected = false;
        }

        public Pipeline selectColumns(int... indices) {
            SheetHelper selectedColumnsSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    newRow.add(index < row.size() ? row.get(index) : "");
                }
                selectedColumnsSheet.add(newRow);
            }
            this.sheet = selectedColumnsSheet.data;
            this.isColumnsSelected = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            SheetHelper filteredSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                if (value.equals(getCellSafely(row, columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet.data;
            this.isFiltered = true;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            SheetHelper filteredSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                if (!"".equals(getCellSafely(row, columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet.data;
            this.isFiltered = true;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            SheetHelper.sortByColumn(this.sheet, columnIndex);
            this.isSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.isSumAggregatable = true;
            this.aggregateColIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            ensureStageOrder();
            SheetHelper exportedSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                exportedSheet.add(row);
            }
            PipelineResult result = new PipelineResult();
            result.rows = exportedSheet.data;
            result.filteredCount = this.sheet.size();

            if (isSumAggregatable && aggregateColIndex != -1) {
                result.aggregateSum = SheetHelper.sumColumn(this.sheet, this.aggregateColIndex);
            } else {
                result.aggregateSum = 0.0;
            }

            return result;
        }

        private void ensureStageOrder() {
            if (!isColumnsSelected || isFiltered || isSorted || isSumAggregatable) {
                selectColumns(SheetHelper.generateDefaultIndices(this.sheet));
            }
            if (!isFiltered || isSorted || isSumAggregatable) {
                // No mandatory filtering, so we do nothing here if no filters were added
            }
            if (!isSorted || isSumAggregatable) {
                // No mandatory sorting, so we do nothing here if no sort was called
            }
            if (isSumAggregatable) {
                // No mandatory sum aggregation setup, so we do nothing extra if no aggregation requested
            }
        }

        private static String getCellSafely(List<String> row, int columnIndex) {
            return columnIndex < row.size() ? row.get(columnIndex) : "";
        }
    }

    static class PipelineResult {
        private List<List<String>> rows;
        private int filteredCount;
        private double aggregateSum;

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvContent = new StringBuilder();
            for (List<String> row : rows) {
                csvContent.append(String.join(",", row));
                csvContent.append("\n");
            }
            if (csvContent.length() > 0) {
                csvContent.setLength(csvContent.length() - 1); // remove trailing newline
            }
            return csvContent.toString();
        }
    }

    private static class SheetHelper {
        static class Sheet extends ArrayList<List<String>> {
            Sheet() {
                super();
            }
        }

        static List<Integer> generateDefaultIndices(List<List<String>> sheet) {
            if (sheet == null || sheet.isEmpty()) {
                return Collections.emptyList();
            }
            return range(0, sheet.get(0).size());
        }

        static List<Integer> range(int from, int toExclusive) {
            List<Integer> indices = new ArrayList<>(toExclusive - from);
            for (int i = from; i < toExclusive; i++) {
                indices.add(i);
            }
            return indices;
        }

        static Sheet parse(String csv) {
            Sheet result = new Sheet();
            for (String line : csv.split("(\r?\n)")) {
                if (line.trim().isEmpty()) {
                    continue; // Ignore lines that are just white space (including empty strings)
                }
                // Split on commas with empty strings being preserved
                result.add(Arrays.asList(line.split("(,(?=[^,]*$))", -1)));
            }
            return result;
        }

        static String export(List<List<String>> sheet) {
            StringBuilder csvContent = new StringBuilder();
            for (List<String> row : sheet) {
                csvContent.append(String.join(",", row));
                csvContent.append("\n");
            }
            if (csvContent.length() > 0) {
                csvContent.setLength(csvContent.length() - 1); // remove trailing newline
            }
            return csvContent.toString();
        }

        static Sheet selectColumns(Sheet sheet, List<Integer> indices) {
            Sheet result = new Sheet();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>(indices.size());
                for (Integer index : indices) {
                    newRow.add(index < row.size() ? row.get(index) : "");
                }
                result.add(newRow);
            }
            return result;
        }

        static Sheet filterEquals(Sheet sheet, int col, String value) {
            Sheet result = new Sheet();
            for (List<String> row : sheet) {
                if (value.equals(getCellSafely(row, col))) {
                    result.add(row);
                }
            }
            return result;
        }

        static Sheet filterNonEmpty(Sheet sheet, int col) {
            Sheet result = new Sheet();
            for (List<String> row : sheet) {
                if (!"".equals(getCellSafely(row, col))) {
                    result.add(row);
                }
            }
            return result;
        }

        static void sortByColumn(List<List<String>> sheet, int col) {
            Collections.sort(sheet, (a, b) -> getCellSafely(a, col).compareTo(getCellSafely(b, col)));
        }

        static double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(getCellSafely(row, col).replaceAll("\\D.*",""));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }

        static String getCellSafely(List<String> row, int columnIndex) {
            return columnIndex < row.size() ? row.get(columnIndex) : "";
        }
    }
}