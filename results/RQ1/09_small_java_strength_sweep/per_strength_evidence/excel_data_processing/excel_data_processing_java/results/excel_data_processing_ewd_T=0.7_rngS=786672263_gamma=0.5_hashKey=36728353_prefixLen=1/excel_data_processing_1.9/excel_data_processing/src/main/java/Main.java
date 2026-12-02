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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                sheet.add(Arrays.asList(line.split(",")));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            List<String> row = sheet.get(i);
            for (int j = 0; j < row.size(); j++) {
                csvBuilder.append(row.get(j));
                if (j < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            if (i < sheet.size() - 1) {
                csvBuilder.append("\n");
            }
        }
        return csvBuilder.toString();
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            List<String> selectedRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    selectedRow.add(row.get(index));
                }
            }
            result.add(selectedRow);
        }
        return result;
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            if (row.get(col).equals(value)) {
                result.add(row);
            }
        }
        return result;
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            if (!row.get(col).isEmpty()) {
                result.add(row);
            }
        }
        return result;
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        List<List<String>> result = new ArrayList<>(sheet);
        Collections.sort(result, Comparator.comparing(row -> row.get(col)));
        return result;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                sum += Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }

    public static class Pipeline {

        private List<List<String>> sheet;
        private List<Integer> selectedIndices;
        private List<Predicate<List<String>>> filters;
        private Integer sortByCol;
        private Integer aggregateSumCol;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedIndices = null;
            this.filters = new ArrayList<>();
            this.sortByCol = null;
            this.aggregateSumCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> row.get(columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> !row.get(columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                sheet = selectColumns(sheet, selectedIndices.stream().mapToInt(i -> i).toArray());
            }
            for (Predicate<List<String>> filter : filters) {
                sheet = filter(sheet, filter);
            }
            if (sortByCol != null) {
                sheet = sortBy(sheet, sortByCol);
            }
            double sum = aggregateSumCol != null ? sumColumn(sheet, aggregateSumCol) : 0.0;
            String export = exportCSV(sheet);
            return new PipelineResult(sheet.size(), sum, export);
        }

        private List<List<String>> filter(List<List<String>> sheet, Predicate<List<String>> filter) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (filter.test(row)) {
                    result.add(row);
                }
            }
            return result;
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

    @FunctionalInterface
    private interface Predicate<T> {
        boolean test(T t);
    }
}