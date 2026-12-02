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
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < rows.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < rows.get(i).size()) {
                        newRow.add(rows.get(i).get(index));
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
            Collections.sort(rows, Comparator.comparing(row -> getCellSafely(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? sumColumn(sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    result.add(Arrays.asList(line.split(",")));
                }
            }
            return result;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                for (int j = 0; j < sheet.get(i).size(); j++) {
                    sb.append(sheet.get(i).get(j));
                    if (j < sheet.get(i).size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }

        private static String getCellSafely(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private static double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    String cellValue = getCellSafely(row, columnIndex);
                    if (!cellValue.isEmpty()) {
                        sum += Double.parseDouble(cellValue);
                    }
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    private static class PipelineResult {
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