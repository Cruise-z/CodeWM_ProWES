import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final String DEMO_CSV_FIXTURE = 
            "\"region\",\"product\",\"qty\",\"price\"\n" +
            "\"US\",\"Widget\",\"3\",\"9.99\"\n" +
            "\"EU\",\"Widget\",\"2\",\"8.50\"\n" +
            "\"US\",\"Gadget\",\"\",\"12.00\"\n" +
            "\"US\",\"Widget\",\"foo\",\"7.25\"\n" +
            "\"APAC\",\"Widget\",\"5\",\"8.00\"\n" +
            "\"US\",\"Widget\",\"1\",\"\"";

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

    public static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public List<List<String>> getRows() {
            return rows;
        }
    }

    public static class Pipeline {
        private final List<List<String>> rawData;
        private List<List<String>> processedData;
        private boolean aggregateConfigured;
        private int aggregateColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.rawData = parseCSV(csvText);
            this.processedData = new ArrayList<>(rawData);
            this.aggregateConfigured = false;
            this.aggregateColumnIndex = -1;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedData = processedData.stream()
                    .map(row -> Arrays.stream(indices)
                            .mapToObj(i -> i < row.size() ? row.get(i) : "")
                            .collect(Collectors.toList()))
                    .collect(Collectors.toList());
            this.processedData = selectedData;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.processedData = processedData.stream()
                    .filter(row -> columnIndex < row.size() && Objects.equals(row.get(columnIndex), value))
                    .collect(Collectors.toList());
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.processedData = processedData.stream()
                    .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                    .collect(Collectors.toList());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.processedData.sort(Comparator.comparing(row -> 
                    columnIndex < row.size() ? row.get(columnIndex) : ""));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            this.aggregateConfigured = true;
            return this;
        }

        public PipelineResult run() {
            if (aggregateConfigured) {
                this.aggregateSum = processedData.stream()
                        .mapToDouble(row -> {
                            try {
                                return Double.parseDouble(row.get(aggregateColumnIndex));
                            } catch (NumberFormatException e) {
                                return 0.0;
                            }
                        })
                        .sum();
            }
            String exportCSV = exportCSV(new Sheet(processedData));
            return new PipelineResult(processedData.size(), aggregateSum, exportCSV);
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

    private static Sheet parseCSV(String csv) {
        return new Sheet(Arrays.stream(csv.split("\r?\n"))
                .skip(1) // skip header
                .map(line -> Arrays.asList(line.split(",", -1))) // split by comma, retain empty cells
                .collect(Collectors.toList()));
    }

    private static String exportCSV(Sheet sheet) {
        return sheet.getRows().stream()
                .map(row -> row.stream().map(Main::escapeCsvField).collect(Collectors.joining(",")))
                .collect(Collectors.joining("\n"));
    }

    private static String escapeCsvField(String field) {
        if (field == null || field.isEmpty()) {
            return "";
        }
        return "\"" + field.replace("\"", "\\\"") + "\"";
    }
}