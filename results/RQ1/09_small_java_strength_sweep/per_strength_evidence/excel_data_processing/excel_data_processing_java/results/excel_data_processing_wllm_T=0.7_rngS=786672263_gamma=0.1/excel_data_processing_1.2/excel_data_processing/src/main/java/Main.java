import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
        private int? aggregateColIndex = null;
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
            this.sheet = this.sheet.stream()
                    .filter(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)))
                    .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = this.sheet.stream()
                    .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                    .toList();
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(this.sheet, Comparator.comparing(row -> 
                    columnIndex < row.size() ? row.get(columnIndex) : ""));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (this.aggregateColIndex != null) {
                this.aggregateSum = sumColumn(this.sheet, this.aggregateColIndex);
            }
            return new PipelineResult(this.sheet, this.aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",", -1);
                    result.add(Arrays.asList(cells));
                }
            }
            return result;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (col < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(col));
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
            return this.rows.size();
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.rows.size(); i++) {
                sb.append(String.join(",", this.rows.get(i)));
                if (i < this.rows.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }
}