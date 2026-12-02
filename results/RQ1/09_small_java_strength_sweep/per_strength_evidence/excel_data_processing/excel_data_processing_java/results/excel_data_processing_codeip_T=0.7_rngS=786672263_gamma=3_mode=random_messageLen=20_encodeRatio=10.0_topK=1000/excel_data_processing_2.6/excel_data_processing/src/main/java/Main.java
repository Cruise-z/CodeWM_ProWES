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
            rows.removeIf(row -> !row.get(columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> row.get(columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Comparator<List<String>> comparator = Comparator.comparing(row -> row.get(columnIndex));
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
                selectColumnsInRows(selectedIndices);
            }
            String csvSnapshot = exportCSV();
            int filteredCount = rows.size();
            double resultAggregateSum = sumColumnIndex != null ? aggregateSum : 0.0;
            return new PipelineResult(filteredCount, resultAggregateSum, csvSnapshot);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("(?:\\r?\\n)+");
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : lines) {
                List<String> row = Arrays.asList(line.split(",", -1));
                parsedRows.add(row);
            }
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).size() == 1 && parsedRows.get(parsedRows.size() - 1).get(0).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1);
            }
            return parsedRows;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    sb.append(row.get(i));
                    if (i < row.size() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            return sb.toString();
        }

        private void selectColumnsInRows(Integer[] indices) {
            for (int i = 0; i < rows.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < rows.get(i).size()) {
                        newRow.add(rows.get(i).get(index));
                    } else {
                        newRow.add("");
                    }
                }
                rows.set(i, newRow);
            }
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double totalSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    totalSum += value;
                } catch (NumberFormatException ignored) {
                    // Non-parseable values are ignored without error
                }
            }
            return totalSum;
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