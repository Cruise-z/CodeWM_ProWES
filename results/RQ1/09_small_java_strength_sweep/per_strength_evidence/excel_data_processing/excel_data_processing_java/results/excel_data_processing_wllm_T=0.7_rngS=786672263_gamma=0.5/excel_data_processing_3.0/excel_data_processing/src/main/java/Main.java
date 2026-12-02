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

        private boolean hasSelectedColumns = false;
        private boolean hasAggregateConfigured = false;

        private Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices.clear();
            selectedIndices.addAll(Arrays.asList(indices));
            hasSelectedColumns = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            applyFilter(row -> value.equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            applyFilter(row -> !"".equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateIndex = columnIndex;
            hasAggregateConfigured = true;
            return this;
        }

        public PipelineResult run() {
            if (hasSelectedColumns) {
                sheet.replaceAll(row -> selectColumns(row, selectedIndices));
            }
            List<List<String>> filteredSheet = new ArrayList<>(sheet);

            PipelineResult result = new PipelineResult(filteredSheet, hasAggregateConfigured ? sumColumn(sheet, aggregateIndex) : 0.0);
            return result;
        }

        private void applyFilter(Comparator<List<String>> filter) {
            sheet.removeIf(row -> filter.compare(row, row) != 0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> filteredSheet;
        private final double aggregateSum;
        private final int filteredCount;

        private PipelineResult(List<List<String>> filteredSheet, double aggregateSum) {
            this.filteredSheet = filteredSheet;
            this.aggregateSum = aggregateSum;
            this.filteredCount = filteredSheet.size();
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(filteredSheet);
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

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (List<String> row : sheet) {
            csvBuilder.append(String.join(",", row)).append("\n");
        }
        return csvBuilder.toString().trim(); // trim removes the trailing newline
    }

    private static List<String> selectColumns(List<String> row, List<Integer> indices) {
        List<String> selectedCells = new ArrayList<>();
        for (Integer index : indices) {
            if (index >= 0 && index < row.size()) {
                selectedCells.add(row.get(index));
            }
        }
        return selectedCells;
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
}