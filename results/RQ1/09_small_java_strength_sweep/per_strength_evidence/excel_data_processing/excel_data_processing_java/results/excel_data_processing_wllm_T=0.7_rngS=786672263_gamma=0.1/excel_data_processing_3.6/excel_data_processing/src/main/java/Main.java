
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = 
              "region,product,qty,price\n"
            + "US,Widget,3,9.99\n"
            + "EU,Widget,2,8.50\n"
            + "US,Gadget,,12.00\n"
            + "US,Widget,foo,7.25\n"
            + "APAC,Widget,5,8.00\n"
            + "US,Widget,1,";
        
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    private static class Pipeline {
        private List<List<String>> sheet;
        private Integer aggregateColIndex = null;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                selectedColumns.add(newRow);
            }
            sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterByCondition(sheet, columnIndex, cell -> cell.equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterByCondition(sheet, columnIndex, cell -> !cell.isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColIndex = columnIndex;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(columnIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, aggregateColIndex != null ? aggregateSum : 0.0);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csvText.split("\\r?\\n")) {
                // Drop only trailing empty lines
                if (!line.trim().isEmpty()) {
                    String[] cells = line.split(",", -1);
                    result.add(Arrays.asList(cells));
                }
            }
            return result;
        }

        private List<List<String>> filterByCondition(List<List<String>> sheet, int columnIndex, Condition condition) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size() && condition.test(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private interface Condition {
            boolean test(String cell);
        }
    }

    private static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size();
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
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

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    csvBuilder.append('\n');
                }
            }
            return csvBuilder.toString();
        }
    }
}