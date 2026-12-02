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

    public static class Pipeline {
        private List<List<String>> sheet;
        private int[] selectIndices;
        private List<Integer> filterEqualsCol;
        private List<String> filterEqualsVal;
        private List<Integer> filterNonEmptyCol;
        private Integer sortByCol;
        private Integer aggregateSumCol;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectIndices = null;
            this.filterEqualsCol = new ArrayList<>();
            this.filterEqualsVal = new ArrayList<>();
            this.filterNonEmptyCol = new ArrayList<>();
            this.sortByCol = null;
            this.aggregateSumCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterEqualsCol.add(columnIndex);
            this.filterEqualsVal.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filterNonEmptyCol.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> processedSheet = sheet;

            // Step 1: Select Columns
            if (selectIndices != null) {
                processedSheet = selectColumns(processedSheet, selectIndices);
            }

            // Step 2: Filtering
            for (int i = 0; i < filterEqualsCol.size(); i++) {
                processedSheet = filterEquals(processedSheet, filterEqualsCol.get(i), filterEqualsVal.get(i));
            }
            for (int col : filterNonEmptyCol) {
                processedSheet = filterNonEmpty(processedSheet, col);
            }

            // Step 3: Sort By
            if (sortByCol != null) {
                processedSheet = sortBy(processedSheet, sortByCol);
            }

            // Step 4: Compute Aggregate Sum
            double aggregateSum = 0.0;
            if (aggregateSumCol != null) {
                aggregateSum = sumColumn(processedSheet, aggregateSumCol);
            }

            return new PipelineResult(processedSheet, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\r?\n");
            List<List<String>> result = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",");
                result.add(Arrays.asList(cells));
            }
            return result;
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                result.add(newRow);
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            return sheet.stream()
                    .filter(row -> col < row.size() && Objects.equals(row.get(col), value))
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
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (col < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(col));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> snapshot;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> snapshot, double aggregateSum) {
            this.snapshot = snapshot;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return snapshot.size() - 1; // Exclude header
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < snapshot.size(); i++) {
                List<String> row = snapshot.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < snapshot.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }
}