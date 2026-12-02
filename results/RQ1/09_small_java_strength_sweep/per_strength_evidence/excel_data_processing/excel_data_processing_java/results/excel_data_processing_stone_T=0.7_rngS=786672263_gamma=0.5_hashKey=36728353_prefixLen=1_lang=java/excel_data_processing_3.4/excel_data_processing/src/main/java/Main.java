import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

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
        private int aggregateSumColumn;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.aggregateSumConfigured = false;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumns.add(newRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : sheet) {
                if (getValueOrDefault(row, columnIndex).equals(value)) {
                    filtered.add(row);
                }
            }
            this.sheet = filtered;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!getValueOrDefault(row, columnIndex).equals("")) {
                    filtered.add(row);
                }
            }
            this.sheet = filtered;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(this::getRowKey(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumConfigured = true;
            this.aggregateSumColumn = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(getValueOrDefault(row, columnIndex));
                    this.aggregateSum += value;
                } catch (NumberFormatException ignored) {}
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, aggregateSumConfigured ? aggregateSum : 0.0);
        }

        private String getValueOrDefault(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private Comparator<List<String>> getRowKey(int columnIndex) {
            return Comparator.comparing((List<String> row) -> getValueOrDefault(row, columnIndex));
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = new ArrayList<>(rows);
            this.filteredCount = rows.size();
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove the last newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] cells = line.split(",", -1); // Preserves empty cells
                sheet.add(Arrays.asList(cells));
            }
        }
        return sheet;
    }
}