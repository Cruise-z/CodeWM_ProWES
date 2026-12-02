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
        private boolean aggregateSumConfigured;
        private int aggregateSumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.aggregateSumConfigured = false;
            this.aggregateSumColumnIndex = -1;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumnsSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumnsSheet.add(newRow);
            }
            this.sheet = selectedColumnsSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> !value.equals(row.getOrDefault(columnIndex, "")));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> "".equals(row.getOrDefault(columnIndex, "")));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet.sort(Comparator.comparing(row -> row.getOrDefault(columnIndex, "")));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumConfigured = true;
            this.aggregateSumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (aggregateSumConfigured) {
                this.aggregateSum = sumColumn(sheet, aggregateSumColumnIndex);
            }
            return new PipelineResult(this.sheet, this.aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.trim().split("\\r?\\n");
            for (String line : lines) {
                result.add(Arrays.asList(line.split(",", -1)));
            }
            if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
                result.remove(result.size() - 1);
            }
            return result;
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(columnIndex).replace("\"", ""));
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
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rowsSnapshot) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }
    }
}