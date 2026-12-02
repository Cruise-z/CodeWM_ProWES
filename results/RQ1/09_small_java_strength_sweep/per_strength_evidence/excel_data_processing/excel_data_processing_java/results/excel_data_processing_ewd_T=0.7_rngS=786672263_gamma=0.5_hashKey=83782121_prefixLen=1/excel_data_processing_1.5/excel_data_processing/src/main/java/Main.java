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
            Collections.sort(sheet, Comparator.comparing(row -> row.getOrDefault(columnIndex, "")));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumConfigured = true;
            this.aggregateSumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    this.aggregateSum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, aggregateSumConfigured ? aggregateSum : 0.0);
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
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rows) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (!csvBuilder.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        List<List<String>> sheet = new ArrayList<>();
        for (String line : lines) {
            sheet.add(Arrays.asList(line.split(",")));
        }
        // Drop only trailing empty line(s)
        while (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
            sheet.remove(sheet.size() - 1);
        }
        return sheet;
    }
}