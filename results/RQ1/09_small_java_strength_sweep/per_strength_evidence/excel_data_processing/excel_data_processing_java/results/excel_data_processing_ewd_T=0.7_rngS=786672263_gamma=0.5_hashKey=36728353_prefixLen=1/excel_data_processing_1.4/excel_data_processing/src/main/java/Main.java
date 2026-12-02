import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    private static final String DEMO_CSV_FIXTURE =
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    public static void main(String[] args) {
        demoPipeline();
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
        private List<Integer> selectedColumns;
        private List<Predicate<List<String>>> filters;
        private Integer sortColumn;
        private Integer aggregateColumn;
        private Double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = null;
            this.filters = new ArrayList<>();
            this.sortColumn = null;
            this.aggregateColumn = null;
            this.aggregateSum = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = Arrays.stream(indices).boxed().toList();
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> value.equals(getCell(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> !"".equals(getCell(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumn = columnIndex;
            this.aggregateSum = 0.0;
            return this;
        }

        public PipelineResult run() {
            applySelection();
            applyFilters();
            applySorting();
            applyAggregation();

            return new PipelineResult(
                    this.sheet.size(),
                    this.aggregateSum,
                    exportCSV(this.sheet)
            );
        }

        private void applySelection() {
            if (selectedColumns != null) {
                this.sheet = this.sheet.stream()
                        .map(row -> selectedColumns.stream()
                                .map(idx -> getCell(row, idx))
                                .toList())
                        .toList();
            }
        }

        private void applyFilters() {
            for (Predicate<List<String>> filter : filters) {
                this.sheet.removeIf(filter.negate());
            }
        }

        private void applySorting() {
            if (sortColumn != null) {
                this.sheet.sort(Comparator.comparing(row -> getCell(row, sortColumn)));
            }
        }

        private void applyAggregation() {
            if (aggregateColumn != null) {
                this.aggregateSum = 0.0;
                for (List<String> row : this.sheet) {
                    try {
                        this.aggregateSum += Double.parseDouble(getCell(row, aggregateColumn));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
        }

        private String getCell(List<String> row, int index) {
            return index < row.size() ? row.get(index) : "";
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, Double aggregateSum, String exportCSV) {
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            sheet.add(Arrays.asList(line.split(",", -1)));
        }
        if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
            sheet.remove(sheet.size() - 1);
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                csvBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            csvBuilder.append("\n");
        }
        if (csvBuilder.length() > 0) {
            csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
        }
        return csvBuilder.toString();
    }

    @FunctionalInterface
    private interface Predicate<T> {
        boolean test(T t);
    }
}