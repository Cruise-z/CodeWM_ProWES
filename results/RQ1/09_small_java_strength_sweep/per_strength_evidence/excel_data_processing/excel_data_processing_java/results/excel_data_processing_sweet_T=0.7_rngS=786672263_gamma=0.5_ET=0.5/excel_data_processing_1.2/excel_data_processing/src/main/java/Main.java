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
        Pipeline pipeline = new Pipeline(demoCsvFixture)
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
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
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
            this.sheet = filterRows(sheet, columnIndex, cell -> cell.equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterRows(sheet, columnIndex, cell -> !cell.isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumConfigured) {
                this.aggregateSum = sumColumn(sheet, sumColumnIndex);
            }
            return new PipelineResult(this.sheet, this.aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    sheet.add(Arrays.asList(line.split(",")));
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            return csvBuilder.toString().trim();
        }

        private List<List<String>> filterRows(List<List<String>> sheet, int columnIndex, Predicate<String> predicate) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && predicate.test(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (row.size() > columnIndex) {
                    try {
                        sum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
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
            return exportCSV(rows);
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            return csvBuilder.toString().trim();
        }
    }

    interface Predicate<T> {
        boolean test(T t);
    }
}