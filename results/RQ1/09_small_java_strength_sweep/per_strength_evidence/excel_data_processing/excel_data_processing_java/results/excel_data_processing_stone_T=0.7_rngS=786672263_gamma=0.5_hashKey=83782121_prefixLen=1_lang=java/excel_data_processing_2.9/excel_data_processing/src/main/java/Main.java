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
        private final List<BiPredicate<List<String>, Integer>> filters = new ArrayList<>();
        private Integer sortByIndex = null;
        private Integer sumIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add((row, index) -> Objects.equals(row.get(index), value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add((row, index) -> !row.get(index).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> processedRows = rows;

            // Apply selected columns
            if (selectedIndices != null) {
                processedRows = processedRows.stream()
                    .map(row -> selectedIndices.stream()
                        .map(i -> i < row.size() ? row.get(i) : "")
                        .collect(Collectors.toList()))
                    .collect(Collectors.toList());
            }

            // Apply filters
            if (!filters.isEmpty()) {
                processedRows = processedRows.stream()
                    .filter(row -> filters.stream()
                        .allMatch(filter -> filter.test(row, 0)))
                    .collect(Collectors.toList());
            }

            // Apply sort
            if (sortByIndex != null) {
                processedRows.sort(Comparator.comparing(row -> row.get(sortByIndex)));
            }

            // Calculate sum
            double sum = 0.0;
            if (sumIndex != null) {
                for (List<String> row : processedRows) {
                    try {
                        sum += Double.parseDouble(row.get(sumIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }

            return new PipelineResult(processedRows, sum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.trim().split("\n");

            for (String line : lines) {
                String[] cells = line.split(",");
                parsedRows.add(Arrays.asList(cells));
            }

            // Remove trailing empty line if present
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1);
            }

            return parsedRows;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final double sum;

        public PipelineResult(List<List<String>> rows, double sum) {
            this.rows = rows;
            this.sum = sum;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return sum;
        }

        public String getExportCSV() {
            return rows.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
        }
    }
}