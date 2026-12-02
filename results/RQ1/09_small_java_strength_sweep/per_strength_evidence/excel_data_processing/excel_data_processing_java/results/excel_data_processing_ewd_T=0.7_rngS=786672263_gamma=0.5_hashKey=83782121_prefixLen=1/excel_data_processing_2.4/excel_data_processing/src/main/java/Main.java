import java.util.*;
import java.util.stream.Collectors;

class Main {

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
        private boolean aggregateSumConfigured = false;
        private int aggregateSumIndex = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateSumConfigured = true;
            aggregateSumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = aggregateSumConfigured ? sumColumn(sheet, aggregateSumIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csv) {
            return Arrays.stream(csv.split("\n"))
                .skip(csv.startsWith("\r") || csv.startsWith("\n") ? 1 : 0) // Handle possible leading empty line
                .map(line -> Arrays.asList(line.split(",", -1))) // Preserve empty cells between commas
                .collect(Collectors.toList());
        }

        private String exportCSV(List<List<String>> sheet) {
            return sheet.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
            return sheet.stream()
                .map(row -> Arrays.stream(indices)
                    .mapToObj(i -> i < row.size() ? row.get(i) : "")
                    .collect(Collectors.toList()))
                .collect(Collectors.toList());
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            return sheet.stream()
                .filter(row -> col < row.size() && Objects.equals(row.get(col), value))
                .collect(Collectors.toList());
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            return sheet.stream()
                .filter(row -> col < row.size() && !row.get(col).isEmpty())
                .collect(Collectors.toList());
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            return sheet.stream()
                .sorted(Comparator.comparing(row -> col < row.size() ? row.get(col) : ""))
                .collect(Collectors.toList());
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            return sheet.stream()
                .mapToDouble(row -> col < row.size() ? parseDouble(row.get(col)) : 0.0)
                .sum();
        }

        private double parseDouble(String value) {
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                return 0.0;
            }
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
}