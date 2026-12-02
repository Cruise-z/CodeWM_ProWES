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
            sheet = parseCSV(csvText);
            aggregateSumConfigured = false;
            aggregateSumColumnIndex = -1;
            aggregateSum = 0.0;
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
            sheet.removeIf(row -> !value.equals(getCellValueOrDefault(row, columnIndex, "")));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> getCellValueOrDefault(row, columnIndex, "").isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet.sort(Comparator.comparing(row -> getCellValueOrDefault(row, columnIndex, "")));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateSumConfigured = true;
            aggregateSumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    aggregateSum += Double.parseDouble(getCellValueOrDefault(row, columnIndex, "0"));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult();
        }

        private String getCellValueOrDefault(List<String> row, int columnIndex, String defaultValue) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : defaultValue;
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedSheet = new ArrayList<>();
            String[] lines = csvText.trim().split("\r?\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    parsedSheet.add(Arrays.asList(line.split(",", -1)));
                }
            }
            return parsedSheet;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> snapshot;

        public PipelineResult() {
            snapshot = new ArrayList<>(Pipeline.sheet);
        }

        public int getFilteredCount() {
            return snapshot.size();
        }

        public double getAggregateSum() {
            return Pipeline.aggregateSumConfigured ? Pipeline.aggregateSum : 0.0;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : snapshot) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (!snapshot.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }
    }
}