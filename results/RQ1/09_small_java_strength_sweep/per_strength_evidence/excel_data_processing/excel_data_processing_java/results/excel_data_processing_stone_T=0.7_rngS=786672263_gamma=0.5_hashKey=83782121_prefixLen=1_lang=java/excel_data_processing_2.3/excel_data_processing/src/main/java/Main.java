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

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public List<List<String>> getRows() {
            return rows;
        }
    }

    public static class Pipeline {
        private final List<List<String>> rows;
        private List<Integer> selectedIndices = null;
        private final List<Predicate<List<String>>> filters = new ArrayList<>();
        private Integer sortIndex = null;
        private Integer sumIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> value.equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> !getCellValue(row, columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> processedRows = new ArrayList<>(this.rows);

            // Apply column selection
            if (selectedIndices != null) {
                processedRows = selectColumns(processedRows, selectedIndices.stream().mapToInt(Integer::intValue).toArray());
            }

            // Apply filters
            for (Predicate<List<String>> filter : filters) {
                processedRows = processedRows.stream().filter(filter).collect(Collectors.toList());
            }

            // Apply sorting
            if (sortIndex != null) {
                processedRows.sort(Comparator.comparing(row -> getCellValue(row, sortIndex)));
            }

            // Calculate sum
            double sum = 0.0;
            if (sumIndex != null) {
                sum = sumColumn(processedRows, sumIndex);
            }

            return new PipelineResult(processedRows, sum);
        }

        private String getCellValue(List<String> row, int columnIndex) {
            return columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\r?\n");
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",");
                parsedRows.add(Arrays.asList(cells));
            }
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1);
            }
            return parsedRows;
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            return sheet.stream()
                .map(row -> Arrays.stream(indices)
                    .mapToObj(index -> index < row.size() ? row.get(index) : "")
                    .collect(Collectors.toList()))
                .collect(Collectors.toList());
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(getCellValue(row, columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rowsSnapshot;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rowsSnapshot, double aggregateSum) {
            this.rowsSnapshot = rowsSnapshot;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rowsSnapshot.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return rowsSnapshot.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
        }
    }
}