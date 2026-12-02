import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Main {

    private static final String DEMO_CSV_FIXTURE =
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    public static void main(String[] args) {
        // Run the demo pipeline and print the results for debugging
        PipelineResult result = demoPipeline();
        System.out.println("Filtered Count: " + result.getFilteredCount());
        System.out.println("Aggregate Sum: " + result.getAggregateSum());
        System.out.println("Export CSV: \n" + result.getExportCSV());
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

    public static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = null;
        private Integer sumColumnIndex = null;
        private Double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.copyOf(indices, indices.length);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows.removeIf(row -> !value.equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> getCellValue(row, columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Comparator<List<String>> comparator = Comparator.comparing(row -> getCellValue(row, columnIndex));
            rows.sort(comparator);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            aggregateSum = sumColumn(rows, sumColumnIndex);
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                List<List<String>> selectedRows = new ArrayList<>();
                for (List<String> row : rows) {
                    List<String> newRow = new ArrayList<>();
                    for (int index : selectedIndices) {
                        if (index >= 0 && index < row.size()) {
                            newRow.add(row.get(index));
                        } else {
                            newRow.add("");
                        }
                    }
                    selectedRows.add(newRow);
                }
                rows = selectedRows;
            }

            String exportCSV = exportCSV(rows);
            return new PipelineResult(rows.size(), aggregateSum, exportCSV);
        }

        private String getCellValue(List<String> row, int columnIndex) {
            if (columnIndex >= 0 && columnIndex < row.size()) {
                return row.get(columnIndex);
            }
            return "";
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\\r?\\n");
            List<List<String>> rows = new ArrayList<>();
            for (String line : lines) {
                rows.add(Arrays.asList(line.split(",", -1)));
            }
            if (!rows.get(rows.size() - 1).get(0).trim().isEmpty()) {
                throw new IllegalArgumentException("Trailing empty line expected");
            }
            // Drop trailing empty line
            if (lines.length > 0) {
                rows.remove(rows.size() - 1);
            }
            return rows;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    sb.append(row.get(i));
                    if (i < row.size() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove trailing newline
            }
            return sb.toString();
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV;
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
}