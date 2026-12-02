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
            List<List<String>> filteredData = new ArrayList<>();
            for (List<String> row : processedData) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                filteredData.add(newRow);
            }
            this.processedData = filteredData;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.processedData = processedData.stream()
                    .filter(row -> value.equals(row.get(columnIndex)))
                    .collect(Collectors.toList());
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.processedData = processedData.stream()
                    .filter(row -> !row.get(columnIndex).isEmpty())
                    .collect(Collectors.toList());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.processedData.sort(Comparator.comparing(row -> row.get(columnIndex)));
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
                        .map(row -> safeParseDouble(row.get(aggregateColumnIndex)))
                        .reduce(0.0, Double::sum);
            }
            return new PipelineResult(processedData, aggregateSum);
        }

        private double safeParseDouble(String value) {
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                return 0.0;
            }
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
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < filteredRows.size(); i++) {
                List<String> row = filteredRows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < filteredRows.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        List<List<String>> rows = Arrays.stream(lines)
                .skip(1) // skip header
                .map(line -> Arrays.asList(line.split("\"?,?\"|\",", -1))) // split on , or ",,"
                .peek(row -> row.replaceAll("\\[\"|\"\\]", "")) // remove leading/trailing "
                .collect(Collectors.toList());
        return new Sheet(rows);
    }

    private static String exportCSV(Sheet sheet) {
        return String.join("\n", sheet.getRows().stream()
                .map(row -> String.join(",", row))
                .toArray(String[]::new));
    }
}