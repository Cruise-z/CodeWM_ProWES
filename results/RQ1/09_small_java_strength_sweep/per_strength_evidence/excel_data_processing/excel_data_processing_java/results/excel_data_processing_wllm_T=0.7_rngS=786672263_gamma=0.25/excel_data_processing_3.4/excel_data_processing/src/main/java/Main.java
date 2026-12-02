
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";

    public static void main(String[] args) {
        // Run a deterministic in-memory demo pipeline and print results
        PipelineResult result = demoPipeline();
        // No external IO or System.exit, just leave no persistent mutable state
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

        private List<List<String>> sheet;
        private boolean[] selectedColumns;
        private boolean[] filterByEqual;
        private String[] filterValues;
        private boolean[] filterByNonEmpty;
        private int? sortByCol = null;
        private int? sumCol = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            initFilters(this.sheet.get(0).size());
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = new boolean[this.sheet.get(0).size()];
            for (int index : indices) {
                if (index >= 0 && index < this.sheet.get(0).size()) {
                    this.selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            ensureFilterArrayCapacity(columnIndex);
            this.filterByEqual[columnIndex] = true;
            this.filterValues[columnIndex] = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            ensureFilterArrayCapacity(columnIndex);
            this.filterByNonEmpty[columnIndex] = true;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            applyColumnSelection();
            applyFilters();
            applySortBy();
            double aggregateSum = computeAggregateSum();
            String export = exportCSV();

            PipelineResult result = new PipelineResult();
            result.rows = this.sheet.subList(1, this.sheet.size()); // Exclude header
            result.filteredCount = result.rows.size();
            result.aggregateSum = aggregateSum;
            result.exportCSV = export;

            resetState(); // Cleanup for deterministic state

            return result;
        }

        private void initFilters(int columns) {
            this.selectedColumns = new boolean[columns];
            Arrays.fill(selectedColumns, true);
            this.filterByEqual = new boolean[columns];
            this.filterValues = new String[columns];
            this.filterByNonEmpty = new boolean[columns];
        }

        private void ensureFilterArrayCapacity(int index) {
            if (index >= this.selectedColumns.length) {
                resizeFilterArrays(index + 1);
            }
        }

        private void resizeFilterArrays(int newSize) {
            this.selectedColumns = Arrays.copyOf(this.selectedColumns, newSize);
            this.filterByEqual = Arrays.copyOf(this.filterByEqual, newSize);
            this.filterValues = Arrays.copyOf(this.filterValues, newSize);
            this.filterByNonEmpty = Arrays.copyOf(this.filterByNonEmpty, newSize);
        }

        private void applyColumnSelection() {
            for (int r = 0; r < this.sheet.size(); r++) {
                List<String> newRow = new ArrayList<>();
                for (int c = 0; c < this.selectedColumns.length; c++) {
                    if (this.selectedColumns[c]) {
                        newRow.add(this.sheet.get(r).get(c));
                    }
                }
                this.sheet.set(r, newRow);
            }
        }

        private void applyFilters() {
            for (int r = this.sheet.size() - 1; r > 0; r--) { // Skip header
                List<String> row = this.sheet.get(r);
                for (int c = 0; c < row.size(); c++) {
                    String cellValue = row.get(c);
                    if (this.filterByEqual[c] && !cellValue.equals(this.filterValues[c])) {
                        this.sheet.remove(r);
                        break;
                    }
                    if (this.filterByNonEmpty[c] && cellValue.isEmpty()) {
                        this.sheet.remove(r);
                        break;
                    }
                }
            }
        }

        private void applySortBy() {
            if (this.sortByCol != null) {
                Collections.sort(this.sheet.subList(1, this.sheet.size()), (a, b) ->
                        a.get(sortByCol).compareTo(b.get(sortByCol))
                );
            }
        }

        private double computeAggregateSum() {
            if (this.sumCol == null || this.sheet.isEmpty()) {
                return 0.0;
            }

            double sum = 0.0;
            for (int r = 1; r < this.sheet.size(); r++) { // Skip header
                try {
                    sum += Double.parseDouble(this.sheet.get(r).get(sumCol));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < this.sheet.size(); r++) {
                if (r > 0) {
                    sb.append("\n");
                }
                for (int c = 0; c < this.sheet.get(r).size(); c++) {
                    sb.append(this.sheet.get(r).get(c));
                    if (c < this.sheet.get(r).size() - 1) {
                        sb.append(",");
                    }
                }
            }
            return sb.toString();
        }

        private void resetState() {
            this.sheet.clear();
            initFilters(0);
            this.sortByCol = null;
            this.sumCol = null;
        }
    }

    public static class PipelineResult {
        private List<List<String>> rows;
        private int filteredCount;
        private double aggregateSum;
        private String exportCSV;

        public int getFilteredCount() {
            return this.filteredCount;
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return this.exportCSV;
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        String[] lines = csvText.split("(\r?\n)+");
        List<List<String>> parsed = new ArrayList<>();
        for (String line : lines) {
            parsed.add(Arrays.asList(line.split(",", -1))); // Preserve empty cells between commas
        }
        return parsed;
    }
}