
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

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
        private int? sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            sumColumnIndex = null;
            aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumColumnIndex != null) {
                this.aggregateSum = sumColumn(sheet, sumColumnIndex);
            }
            return new PipelineResult(sheet, this.aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csvText.split("\\r?\\n")) {
                // Drop only trailing empty line(s).
                if (!line.isEmpty() || !result.isEmpty()) {
                    result.add(Arrays.asList(line.split(",", -1))); // -1 to preserve empty cells
                }
            }
            return result;
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                result.add(selectedRow);
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(col))) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>(sheet);
            Collections.sort(result, Comparator.comparing(row -> row.get(col)));
            return result;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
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
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }
}