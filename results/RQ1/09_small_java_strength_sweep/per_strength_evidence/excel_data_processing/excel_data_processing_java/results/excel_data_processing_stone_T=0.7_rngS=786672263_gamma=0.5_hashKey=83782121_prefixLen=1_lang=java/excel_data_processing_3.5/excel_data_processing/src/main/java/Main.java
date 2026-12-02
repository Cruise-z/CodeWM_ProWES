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
        private final List<List<String>> rows;
        private List<Integer> columnIndices;
        private List<Integer> filterIndices;
        private String filterValue;
        private List<Integer> nonEmptyFilterIndices;
        private Integer sortByIndex;
        private Integer aggregateSumIndex;
        private Double aggregateSum;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.columnIndices = null;
            this.filterIndices = new ArrayList<>();
            this.filterValue = "";
            this.nonEmptyFilterIndices = new ArrayList<>();
            this.sortByIndex = null;
            this.aggregateSumIndex = null;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            this.columnIndices = Arrays.stream(indices).boxed().collect(Collectors.toList());
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterIndices.add(columnIndex);
            this.filterValue = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.nonEmptyFilterIndices.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> processedRows = rows;

            // Apply column selection
            if (columnIndices != null) {
                processedRows = selectColumns(processedRows, columnIndices.stream().mapToInt(i -> i).toArray());
            }

            // Apply filters
            for (int i = 0; i < filterIndices.size(); i++) {
                processedRows = filterEquals(processedRows, filterIndices.get(i), filterValue);
            }
            for (int i : nonEmptyFilterIndices) {
                processedRows = filterNonEmpty(processedRows, i);
            }

            // Apply sort
            if (sortByIndex != null) {
                processedRows = sortBy(processedRows, sortByIndex);
            }

            // Compute aggregate sum
            if (aggregateSumIndex != null) {
                this.aggregateSum = sumColumn(processedRows, aggregateSumIndex);
            }

            // Return result
            return new PipelineResult(processedRows, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\r?\n");
            return Arrays.stream(lines)
                    .skip(1) // skip header
                    .map(line -> Arrays.asList(line.split(",", -1)))
                    .collect(Collectors.toList());
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            return sheet.stream()
                    .map(row -> Arrays.stream(indices)
                            .mapToObj(i -> i < row.size() ? row.get(i) : "")
                            .collect(Collectors.toList()))
                    .collect(Collectors.toList());
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            return sheet.stream()
                    .filter(row -> col < row.size() && value.equals(row.get(col)))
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
                    .map(row -> col < row.size() ? row.get(col) : "")
                    .reduce(0.0, (sum, cell) -> {
                        try {
                            return sum + Double.parseDouble(cell);
                        } catch (NumberFormatException e) {
                            return sum;
                        }
                    }, Double::sum);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> processedRows;
        private final double aggregateSum;

        private PipelineResult(List<List<String>> processedRows, double aggregateSum) {
            this.processedRows = processedRows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return processedRows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : processedRows) {
                csvBuilder.append(row.stream().collect(Collectors.joining(","))).append("\n");
            }
            if (!processedRows.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // remove trailing newline
            }
            return csvBuilder.toString();
        }
    }
}