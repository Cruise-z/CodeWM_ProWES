
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    public static void main(String[] args) {
        // Runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static class Pipeline {
        private List<List<String>> sheet;
        private boolean[] selectedColumns;
        private List<Integer> filtersEqual;
        private List<Integer> filtersNonEmpty;
        private Integer sortByCol;
        private Integer aggregateCol;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            Arrays.fill(selectedColumns, true);
            this.filtersEqual = new ArrayList<>();
            this.filtersNonEmpty = new ArrayList<>();
            this.sortByCol = null;
            this.aggregateCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filtersEqual.add(columnIndex);
            filtersEqual.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filtersNonEmpty.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSheet = new ArrayList<>(sheet);

            // Apply selected columns
            for (int i = filteredSheet.size() - 1; i >= 0; i--) {
                List<String> row = filteredSheet.get(i);
                List<String> newRow = new ArrayList<>();
                for (int j = 0; j < row.size(); j++) {
                    if (selectedColumns[j]) {
                        newRow.add(row.get(j));
                    }
                }
                filteredSheet.set(i, newRow);
            }

            // Apply equal filters
            for (int i = filtersEqual.size() - 1; i >= 0; i -= 2) {
                int colIndex = filtersEqual.get(i - 1);
                String value = filtersEqual.get(i);
                for (int j = filteredSheet.size() - 1; j >= 1; j--) { // Skip header
                    List<String> row = filteredSheet.get(j);
                    if (!row.get(colIndex).equals(value)) {
                        filteredSheet.remove(j);
                    }
                }
            }

            // Apply non-empty filters
            for (int colIndex : filtersNonEmpty) {
                for (int j = filteredSheet.size() - 1; j >= 1; j--) { // Skip header
                    List<String> row = filteredSheet.get(j);
                    if (row.get(colIndex).isEmpty()) {
                        filteredSheet.remove(j);
                    }
                }
            }

            // Sort by column
            if (sortByCol != null) {
                Collections.sort(filteredSheet.subList(1, filteredSheet.size()), Comparator.comparing(row -> row.get(sortByCol)));
            }

            // Calculate aggregate sum
            double aggregateSum = 0.0;
            if (aggregateCol != null) {
                for (int i = 1; i < filteredSheet.size(); i++) { // Skip header
                    List<String> row = filteredSheet.get(i);
                    try {
                        aggregateSum += Double.parseDouble(row.get(aggregateCol));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }

            return new PipelineResult(filteredSheet, aggregateSum);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                result.add(Arrays.asList(line.split(",", -1)));
            }
            return result;
        }
    }

    private static class PipelineResult {
        private final List<List<String>> resultSheet;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> resultSheet, double aggregateSum) {
            this.resultSheet = resultSheet;
            this.filteredCount = resultSheet.size() - 1; // Exclude header
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : resultSheet) {
                sb.append(String.join(",", row));
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove trailing newline
            }
            return sb.toString();
        }
    }
}