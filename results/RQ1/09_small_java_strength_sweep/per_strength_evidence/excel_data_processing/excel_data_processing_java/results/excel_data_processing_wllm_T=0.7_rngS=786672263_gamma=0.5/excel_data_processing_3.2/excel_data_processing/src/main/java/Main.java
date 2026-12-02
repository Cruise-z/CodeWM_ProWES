import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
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
        private final List<List<String>> sheet;
        private final List<Integer> selectedIndices = new ArrayList<>();
        private Integer aggregateIndex = null;

        private boolean hasFilters = false;
        private boolean hasSort = false;
        private boolean hasAggregate = false;

        private int filteredCount = 0;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices.clear();
            selectedIndices.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            hasFilters = true;
            sheet.removeIf(row -> !value.equals(selectCell(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            hasFilters = true;
            sheet.removeIf(row -> "".equals(selectCell(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            hasSort = true;
            Collections.sort(sheet, Comparator.comparing(row -> selectCell(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            hasAggregate = true;
            aggregateIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (!selectedIndices.isEmpty()) {
                applyColumnSelection();
            }
            if (hasFilters || hasSort || hasAggregate) {
                applyFiltersAndSorting();
            }
            if (hasAggregate && aggregateIndex != null) {
                calculateAggregateSum();
            }
            return new PipelineResult();
        }

        private void applyColumnSelection() {
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (Integer index : selectedIndices) {
                    if (index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                sheet.set(sheet.indexOf(row), selectedRow);
            }
        }

        private void applyFiltersAndSorting() {
            filteredCount = sheet.size();
        }

        private void calculateAggregateSum() {
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(selectCell(row, aggregateIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }

        private String selectCell(List<String> row, int index) {
            return index < row.size() ? row.get(index) : "";
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final List<List<String>> snapshot;

        private PipelineResult() {
            filteredCount = Main.Pipeline.filteredCount;
            aggregateSum = Main.Pipeline.aggregateSum;
            snapshot = new ArrayList<>(Main.Pipeline.sheet);
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : snapshot) {
                csvBuilder.append(String.join(",", row));
                csvBuilder.append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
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