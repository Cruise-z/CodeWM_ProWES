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
        private final double aggregateSum;

        public PipelineResult(List<List<String>> filteredRows, double aggregateSum) {
            this.filteredRows = filteredRows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredRows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : filteredRows) {
                csvBuilder.append(row.stream().map(Main::escapeCsvField).collect(Collectors.joining(","))).append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }

        private static String escapeCsvField(String field) {
            if (field == null || field.isEmpty() || field.contains(",") || field.contains("\"")) {
                return "\"" + field.replace("\"", "\"\"") + "\"";
            }
            return field;
        }
    }

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        return new Sheet(Arrays.stream(lines)
                .skip(1) // skip header
                .map(line -> Arrays.stream(line.split(",", -1))
                        .map(field -> field.equals("") ? "" : field)
                        .collect(Collectors.toList()))
                .collect(Collectors.toList()));
    }

    private static String exportCSV(Sheet sheet) {
        return String.join("\n", sheet.getRows().stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.toList()));
    }

    private static Sheet selectColumns(Sheet sheet, int[] indices) {
        return new Sheet(sheet.getRows().stream()
                .map(row -> Arrays.stream(indices)
                        .mapToObj(index -> index < row.size() ? row.get(index) : "")
                        .collect(Collectors.toList()))
                .collect(Collectors.toList()));
    }

    private static Sheet filterEquals(Sheet sheet, int columnIndex, String value) {
        return new Sheet(sheet.getRows().stream()
                .filter(row -> Objects.equals(row.get(columnIndex), value))
                .collect(Collectors.toList()));
    }

    private static Sheet filterNonEmpty(Sheet sheet, int columnIndex) {
        return new Sheet(sheet.getRows().stream()
                .filter(row -> !row.get(columnIndex).isEmpty())
                .collect(Collectors.toList()));
    }

    private static Sheet sortBy(Sheet sheet, int columnIndex) {
        return new Sheet(sheet.getRows().stream()
                .sorted(Comparator.comparing(row -> 
                    columnIndex < row.size() ? row.get(columnIndex) : ""))
                .collect(Collectors.toList()));
    }

    private static double sumColumn(Sheet sheet, int columnIndex) {
        double sum = 0.0;
        for (List<String> row : sheet.getRows()) {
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