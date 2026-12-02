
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
                selectedColumnsSheet.addRow(newRow);
            }
            this.sheet = selectedColumnsSheet.data();
            this.isColumnsSelected = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            SheetHelper filteredSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                if (value.equals(row.get(columnIndex))) {
                    filteredSheet.addRow(row);
                }
            }
            this.sheet = filteredSheet.data();
            this.isFiltered = true;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            SheetHelper filteredSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                if (!row.get(columnIndex).equals("")) {
                    filteredSheet.addRow(row);
                }
            }
            this.sheet = filteredSheet.data();
            this.isFiltered = true;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(this.sheet, (a, b) -> a.get(columnIndex).compareTo(b.get(columnIndex)));
            this.isSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColIndex = columnIndex;
            this.isSumAggregatable = true;
            return this;
        }

        public PipelineResult run() {
            ensurePostProcessSteps();

            SheetHelper processedSheet = new SheetHelper();
            for (List<String> row : this.sheet) {
                processedSheet.addRow(new ArrayList<>(row));
            }

            double aggregateSum = this.isSumAggregatable ? sumColumn(processedSheet.data(), this.aggregateColIndex) : 0.0;

            return new PipelineResult(processedSheet.data(), (int) processedSheet.data().size(), aggregateSum);
        }

        private void ensurePostProcessSteps() {
            if (!isColumnsSelected || !isFiltered || !isSorted || (isSumAggregatable && !isColumnsSelected)) {
                throw new IllegalStateException("Invalid pipeline sequence");
            }
        }
    }

    static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;

        PipelineResult(List<List<String>> rows, int filteredCount, double aggregateSum) {
            this.rows = rows;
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
            StringBuilder csvContent = new StringBuilder();
            for (List<String> row : this.rows) {
                csvContent.append(String.join(",", row)).append("\n");
            }
            return csvContent.substring(0, csvContent.length() - 1); // remove trailing newline
        }
    }

    private static class SheetHelper {
        private final List<List<String>> data;

        SheetHelper() {
            this.data = new ArrayList<>();
        }

        void addRow(List<String> newRow) {
            this.data.add(newRow);
        }

        List<List<String>> data() {
            return this.data;
        }
    }

    private static SheetHelper parseCSV(String csv) {
        String[] rows = csv.split("\\r?\\n");
        SheetHelper sheet = new SheetHelper();
        for (String row : rows) {
            String[] cells = row.split(",", -1); // -1 to handle empty strings between commas
            sheet.addRow(Arrays.asList(cells));
        }
        return sheet;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                sum += Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                // Ignore non-numeric values
            }
        }
        return sum;
    }
}