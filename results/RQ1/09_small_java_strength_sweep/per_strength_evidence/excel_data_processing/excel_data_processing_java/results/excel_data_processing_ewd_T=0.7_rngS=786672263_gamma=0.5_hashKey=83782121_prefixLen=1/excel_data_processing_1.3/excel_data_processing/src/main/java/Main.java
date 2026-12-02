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
        private int aggregateColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.aggregateSumConfigured = false;
            this.aggregateColumnIndex = -1;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            this.sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && value.equals(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    String cell1 = row1.size() > columnIndex ? row1.get(columnIndex) : "";
                    String cell2 = row2.size() > columnIndex ? row2.get(columnIndex) : "";
                    return cell1.compareTo(cell2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            this.aggregateSumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            if (aggregateSumConfigured) {
                for (List<String> row : sheet) {
                    if (row.size() > aggregateColumnIndex) {
                        try {
                            double value = Double.parseDouble(row.get(aggregateColumnIndex));
                            aggregateSum += value;
                        } catch (NumberFormatException e) {
                            // Ignore non-parseable values
                        }
                    }
                }
            }
            return new PipelineResult(this.sheet, aggregateSum);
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
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (!rowsSnapshot.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csvText.trim().split("\\r?\\n");
        for (String line : lines) {
            sheet.add(Arrays.asList(line.split(",")));
        }
        if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
            sheet.remove(sheet.size() - 1); // Drop trailing empty line if present
        }
        return sheet;
    }
}