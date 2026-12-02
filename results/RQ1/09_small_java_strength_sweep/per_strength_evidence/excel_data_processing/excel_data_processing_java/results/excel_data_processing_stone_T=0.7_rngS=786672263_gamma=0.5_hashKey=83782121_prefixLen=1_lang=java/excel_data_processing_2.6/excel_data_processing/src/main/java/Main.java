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
        private Integer sumByIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add((row, col) -> value.equals(row.get(col)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add((row, col) -> !row.get(col).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumByIndex = columnIndex;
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
            for (BiPredicate<List<String>, Integer> filter : filters) {
                int finalCol = selectedIndices != null ? selectedIndices.indexOf(sortByIndex) : sortByIndex;
                processedRows = processedRows.stream()
                    .filter(row -> filter.test(row, finalCol))
                    .collect(Collectors.toList());
            }

            // Apply sort
            if (sortByIndex != null) {
                int finalCol = selectedIndices != null ? selectedIndices.indexOf(sortByIndex) : sortByIndex;
                processedRows.sort(Comparator.comparing(row -> row.get(finalCol)));
            }

            // Calculate sum
            double sum = 0.0;
            if (sumByIndex != null) {
                int finalCol = selectedIndices != null ? selectedIndices.indexOf(sumByIndex) : sumByIndex;
                for (List<String> row : processedRows) {
                    try {
                        sum += Double.parseDouble(row.get(finalCol));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }

            // Return result
            return new PipelineResult(processedRows, sum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("(?<!\\r)\\n");
            List<List<String>> parsedRows = new ArrayList<>();

            for (String line : lines) {
                parsedRows.add(Arrays.asList(line.split(",", -1)));
            }

            // Remove trailing empty line if exists
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).stream().allMatch(String::isEmpty)) {
                parsedRows.remove(parsedRows.size() - 1);
            }

            return parsedRows;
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
            return filteredRows.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
        }
    }
}