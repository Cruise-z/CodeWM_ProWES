import java.util.*;
import java.util.stream.Collectors;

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
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
        
        return pipeline.run();
    }

    private static List<List<String>> parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        return Arrays.stream(lines)
                     .skip(lines.length > 1 && lines[lines.length - 1].isEmpty() ? 1 : 0)
                     .map(line -> Arrays.asList(line.split(",", -1)))
                     .collect(Collectors.toList());
    }

    private static String exportCSV(List<List<String>> sheet) {
        return sheet.stream()
                    .map(row -> String.join(",", row))
                    .collect(Collectors.joining("\n"));
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        return sheet.stream()
                    .map(row -> Arrays.stream(indices)
                                      .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                      .collect(Collectors.toList()))
                    .collect(Collectors.toList());
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        return sheet.stream()
                    .filter(row -> col < row.size() && Objects.equals(row.get(col), value))
                    .collect(Collectors.toList());
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        return sheet.stream()
                    .filter(row -> col < row.size() && !row.get(col).isEmpty())
                    .collect(Collectors.toList());
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        return sheet.stream()
                    .sorted(Comparator.comparing(row -> col < row.size() ? row.get(col) : ""))
                    .collect(Collectors.toList());
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        return sheet.stream()
                    .flatMap(row -> {
                        try {
                            return col < row.size() ? Optional.of(Double.parseDouble(row.get(col))) : Optional.empty();
                        } catch (NumberFormatException e) {
                            return Optional.empty();
                        }
                    })
                    .reduce(0.0, Double::sum);
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean hasAggregateConfigured = false;
        private int aggregateColumn = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.sheet = selectColumns(this.sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = sortBy(this.sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.hasAggregateConfigured = true;
            this.aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = hasAggregateConfigured ? sumColumn(this.sheet, aggregateColumn) : 0.0;
            return new PipelineResult(this.sheet, aggregateSum);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.filteredCount = rows.size();
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return this.filteredCount;
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(this.rows);
        }
    }
}