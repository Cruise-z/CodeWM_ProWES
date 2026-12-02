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
        demoPipeline();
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

        private List<List<String>> sheet;
        private boolean aggregateConfigured = false;
        private int aggregateColumn = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> !value.equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> "".equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet.sort(Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateConfigured = true;
            aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double sum = 0.0;
            if (aggregateConfigured) {
                for (List<String> row : sheet) {
                    try {
                        sum += Double.parseDouble(row.get(aggregateColumn));
                    } catch (NumberFormatException ignored) {}
                }
            }
            return new PipelineResult(sheet, sum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.trim().split("(?<!\\r)\\n");
            for (String line : lines) {
                result.add(Arrays.asList(line.split(",", -1)));
            }
            return result;
        }
    }

    public static class PipelineResult {

        private final List<List<String>> rows;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : rows) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                for (int i = 0; i < row.size(); i++) {
                    if (i > 0) {
                        sb.append(",");
                    }
                    sb.append(row.get(i));
                }
            }
            return sb.toString();
        }
    }
}