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

    private static class Sheet {
        private final List<List<String>> rows;

        private Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        private List<String> getRow(int index) {
            return rows.get(index);
        }

        private int getRowCount() {
            return rows.size();
        }

        private List<String> getColumn(int index) {
            return rows.stream().map(row -> index < row.size() ? row.get(index) : "").collect(Collectors.toList());
        }

        private List<List<String>> getAllRows() {
            return rows;
        }
    }

    public static class Pipeline {
        private final List<List<String>> rawData;
        private List<Integer> columnIndices;
        private List<Integer> filterIndices;
        private String filterValue;
        private List<Integer> nonEmptyFilterIndices;
        private Integer sortByIndex;
        private Integer aggregateSumIndex;
        private Double aggregateSum;

        public Pipeline(String csvText) {
            this.rawData = parseCSV(csvText);
            this.columnIndices = null;
            this.filterIndices = null;
            this.filterValue = null;
            this.nonEmptyFilterIndices = null;
            this.sortByIndex = null;
            this.aggregateSumIndex = null;
            this.aggregateSum = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.columnIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterIndices = columnIndices != null && columnIndices.contains(columnIndex) 
                               ? Collections.singletonList(columnIndices.indexOf(columnIndex))
                               : Collections.singletonList(columnIndex);
            this.filterValue = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.nonEmptyFilterIndices = columnIndices != null && columnIndices.contains(columnIndex) 
                                         ? Collections.singletonList(columnIndices.indexOf(columnIndex))
                                         : Collections.singletonList(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndices != null && columnIndices.contains(columnIndex) 
                               ? columnIndices.indexOf(columnIndex)
                               : columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumIndex = columnIndices != null && columnIndices.contains(columnIndex) 
                                    ? columnIndices.indexOf(columnIndex)
                                    : columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredAndSortedData = processPipeline();
            int filteredCount = filteredAndSortedData.size();
            double sum = (aggregateSumIndex != null) 
                       ? calculateAggregateSum(filteredAndSortedData, aggregateSumIndex)
                       : 0.0;
            String exportCSV = exportCSV(new Sheet(filteredAndSortedData));
            return new PipelineResult(exportCSV, filteredCount, sum);
        }

        private List<List<String>> processPipeline() {
            List<List<String>> processedData = selectColumns(rawData, columnIndices);
            processedData = filterEquals(processedData, filterIndices, filterValue);
            processedData = filterNonEmpty(processedData, nonEmptyFilterIndices);
            if (sortByIndex != null) {
                processedData = sortBy(processedData, sortByIndex);
            }
            return processedData;
        }

        private List<List<String>> selectColumns(List<List<String>> rawData, List<Integer> indices) {
            if (indices == null || indices.isEmpty()) {
                return rawData;
            }
            return rawData.stream()
                    .map(row -> indices.stream()
                            .map(i -> i < row.size() ? row.get(i) : "")
                            .collect(Collectors.toList()))
                    .collect(Collectors.toList());
        }

        private List<List<String>> filterEquals(List<List<String>> rawData, List<Integer> indices, String value) {
            if (indices == null || indices.isEmpty() || value == null) {
                return rawData;
            }
            int columnIndex = indices.get(0); // Assuming single index for filter
            return rawData.stream()
                    .filter(row -> columnIndex < row.size() && Objects.equals(row.get(columnIndex), value))
                    .collect(Collectors.toList());
        }

        private List<List<String>> filterNonEmpty(List<List<String>> rawData, List<Integer> indices) {
            if (indices == null || indices.isEmpty()) {
                return rawData;
            }
            int columnIndex = indices.get(0); // Assuming single index for filter
            return rawData.stream()
                    .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                    .collect(Collectors.toList());
        }

        private List<List<String>> sortBy(List<List<String>> rawData, int columnIndex) {
            return rawData.stream()
                    .sorted(Comparator.comparing(row -> columnIndex < row.size() ? row.get(columnIndex) : ""))
                    .collect(Collectors.toList());
        }

        private double calculateAggregateSum(List<List<String>> rawData, int columnIndex) {
            return rawData.stream()
                    .mapToDouble(row -> columnIndex < row.size() ? parseDouble(row.get(columnIndex)) : 0.0)
                    .sum();
        }

        private double parseDouble(String value) {
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }

        private String exportCSV(Sheet sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet.getAllRows()) {
                csvBuilder.append(row.stream().map(Main::escapeCsvField).collect(Collectors.joining(",")));
                csvBuilder.append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }

        private static String escapeCsvField(String field) {
            if (field == null || field.isEmpty()) {
                return "";
            }
            if (field.matches("[^,\\n\\r\"]*")) {
                return field;
            }
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
    }

    public static class PipelineResult {
        private final String exportCSV;
        private final int filteredCount;
        private final double aggregateSum;

        private PipelineResult(String exportCSV, int filteredCount, double aggregateSum) {
            this.exportCSV = exportCSV;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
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
        return Arrays.stream(csv.trim().split("\n"))
                .skip(1) // skip header
                .map(line -> Arrays.stream(line.split(",", -1)).collect(Collectors.toList()))
                .collect(Collectors.toList());
    }
}