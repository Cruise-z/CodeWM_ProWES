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
            this.filters.add(row -> value.equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> !row.get(columnIndex).isEmpty());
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
            List<List<String>> processedRows = rows;
            
            // Apply column selection
            if (selectedIndices != null) {
                processedRows = selectColumns(processedRows, selectedIndices.stream().mapToInt(i -> i).toArray());
            }

            // Apply filters
            for (Predicate<List<String>> filter : filters) {
                processedRows = processedRows.stream().filter(filter).collect(Collectors.toList());
            }

            // Apply sort
            if (sortIndex != null) {
                processedRows.sort(Comparator.comparing(row -> row.get(sortIndex)));
            }

            // Calculate the aggregate sum if configured
            double aggregateSum = 0.0;
            if (sumIndex != null) {
                for (List<String> row : processedRows) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(sumIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }

            return new PipelineResult(processedRows, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\r?\n");
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",");
                parsedRows.add(Arrays.asList(cells));
            }
            return parsedRows.subList(1, parsedRows.size()); // skip header
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            return sheet.stream()
                .map(row -> {
                    List<String> newRow = new ArrayList<>();
                    for (int index : indices) {
                        if (index >= 0 && index < row.size()) {
                            newRow.add(row.get(index));
                        } else {
                            newRow.add("");
                        }
                    }
                    return newRow;
                })
                .collect(Collectors.toList());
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
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            return csvBuilder.toString().trim(); // remove trailing newline
        }
    }
}