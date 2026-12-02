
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
        private List<Integer> filtersEqualIndexValuePairs;
        private List<Integer> filtersNonEmptyIndices;
        private Integer sortByIndex;
        private Integer aggregateSumIndex;
        private boolean isAggregateSumConfigured;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            Arrays.fill(selectedColumns, true);
            this.filtersEqualIndexValuePairs = new ArrayList<>();
            this.filtersNonEmptyIndices = new ArrayList<>();
            this.sortByIndex = null;
            this.aggregateSumIndex = null;
            this.isAggregateSumConfigured = false;
        }

        public Pipeline selectColumns(int... indices) {
            Arrays.fill(selectedColumns, false);
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filtersEqualIndexValuePairs.add(columnIndex);
            filtersEqualIndexValuePairs.add(value.length());
            filtersEqualIndexValuePairs.addAll(Arrays.asList(value.split("")));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filtersNonEmptyIndices.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumIndex = columnIndex;
            this.isAggregateSumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            applyColumnSelection();
            applyFilters();
            applySort();
            double aggregateSum = isAggregateSumConfigured ? calculateAggregateSum() : 0.0;
            String exportCsv = exportCSV();
            return new PipelineResult(sheet.size(), aggregateSum, exportCsv);
        }

        private void applyColumnSelection() {
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int i = 0; i < row.size(); i++) {
                    if (selectedColumns[i]) {
                        selectedRow.add(row.get(i));
                    }
                }
                sheet.set(sheet.indexOf(row), selectedRow);
            }
        }

        private void applyFilters() {
            for (int i = sheet.size() - 1; i >= 0; i--) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < filtersEqualIndexValuePairs.size(); j += (filtersEqualIndexValuePairs.get(j + 1) + 2)) {
                    int index = filtersEqualIndexValuePairs.get(j);
                    String value = String.join("", filtersEqualIndexValuePairs.subList(j + 2, j + 2 + filtersEqualIndexValuePairs.get(j + 1)));
                    if (!row.get(index).equals(value)) {
                        sheet.remove(i);
                        break;
                    }
                }
                for (int index : filtersNonEmptyIndices) {
                    if (row.get(index).isEmpty()) {
                        sheet.remove(i);
                        break;
                    }
                }
            }
        }

        private void applySort() {
            if (sortByIndex != null) {
                Collections.sort(sheet, Comparator.comparing(row -> row.get(sortByIndex)));
            }
        }

        private double calculateAggregateSum() {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(aggregateSumIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                sb.append(String.join(",", row));
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove trailing newline
            }
            return sb.toString();
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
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

    private static List<List<String>> parseCSV(String csvText) {
        String[] lines = csvText.split("\\r?\\n");
        List<List<String>> parsed = new ArrayList<>();
        for (String line : lines) {
            parsed.add(Arrays.asList(line.split(",", -1))); // -1 to preserve empty cells between commas
        }
        // Drop only trailing empty line(s)
        while (!parsed.isEmpty() && parsed.get(parsed.size() - 1).isEmpty()) {
            parsed.remove(parsed.size() - 1);
        }
        return parsed;
    }
}