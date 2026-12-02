import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    private static final String demoCsvFixture = 
        "region,product,qty,price\n" +
        "US,Widget,3,9.99\n" +
        "EU,Widget,2,8.50\n" +
        "US,Gadget,,12.00\n" +
        "US,Widget,foo,7.25\n" +
        "APAC,Widget,5,8.00\n" +
        "US,Widget,1,";

    public static void main(String[] args) {
        // Run the demo pipeline which is deterministic
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        return new Pipeline(demoCsvFixture)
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

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < rows.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < rows.get(i).size()) {
                        newRow.add(rows.get(i).get(index));
                    } else {
                        newRow.add("");
                    }
                }
                rows.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows.removeIf(row -> !value.equals(getCellSafely(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> "".equals(getCellSafely(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            rows.sort(Comparator.comparing(row -> getCellSafely(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = sumColumn(rows, columnIndex);
            int filteredCount = rows.size();
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    result.add(Arrays.asList(line.split(",")));
                }
            }
            return result;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }

        private static double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                String cellValue = getCellSafely(row, col);
                try {
                    sum += Double.parseDouble(cellValue);
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private static String getCellSafely(List<String> row, int col) {
            return col < row.size() ? row.get(col) : "";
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