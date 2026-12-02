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
                this.aggregateSum = sumColumn(processedData, aggregateColumnIndex);
            }
            return new PipelineResult(processedData, aggregateSum);
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (columnIndex < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> filteredRows;
        private final double aggregatedSum;

        public PipelineResult(List<List<String>> filteredRows, double aggregatedSum) {
            this.filteredRows = filteredRows;
            this.aggregatedSum = aggregatedSum;
        }

        public int getFilteredCount() {
            return filteredRows.size();
        }

        public double getAggregateSum() {
            return aggregatedSum;
        }

        public String getExportCSV() {
            return joinSheet(filteredRows);
        }
    }

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        List<List<String>> rows = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            List<String> row = new ArrayList<>();
            for (String part : parts) {
                // Strip quotes if present
                if (part.startsWith("\"") && part.endsWith("\"")) {
                    part = part.substring(1, part.length() - 1);
                }
                row.add(part);
            }
            rows.add(row);
        }
        return new Sheet(rows.subList(1, rows.size())); // skip header
    }

    private static String exportCSV(Sheet sheet) {
        return joinSheet(sheet.getRows());
    }

    private static String joinSheet(List<List<String>> sheet) {
        return sheet.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
    }
}