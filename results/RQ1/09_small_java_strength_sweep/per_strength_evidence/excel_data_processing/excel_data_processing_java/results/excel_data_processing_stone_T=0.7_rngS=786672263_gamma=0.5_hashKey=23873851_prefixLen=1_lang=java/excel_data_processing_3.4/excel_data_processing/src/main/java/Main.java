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
        // Run the demo pipeline
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(DEMO_CSV_FIXTURE);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private final List<List<String>> rows;
        private boolean sumConfigured = false;
        private int columnIndexForSum = -1;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedRows.add(selectedRow);
            }
            this.rows.clear();
            this.rows.addAll(selectedRows);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && (row.get(columnIndex).equals(value) || (row.get(columnIndex).isEmpty() && value.isEmpty()))) {
                    filteredRows.add(row);
                }
            }
            this.rows.clear();
            this.rows.addAll(filteredRows);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows.clear();
            this.rows.addAll(filteredRows);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    String cell1 = row1.get(columnIndex);
                    String cell2 = row2.get(columnIndex);
                    return cell1.compareTo(cell2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.columnIndexForSum = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : rows) {
                if (row.size() > columnIndex) {
                    try {
                        double value = Double.parseDouble(row.get(columnIndex));
                        aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return this;
        }

        public Main.PipelineResult run() {
            return new Main.PipelineResult(rows, sumConfigured ? aggregateSum : 0.0);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cells = line.split(",", -1);
                parsedRows.add(Arrays.asList(cells));
            }
            return parsedRows;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> snapshot;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> snapshot, double aggregateSum) {
            this.snapshot = new ArrayList<>(snapshot);
            this.filteredCount = this.snapshot.size() - 1; // exclude header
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
            for (int i = 0; i < snapshot.size(); i++) {
                List<String> row = snapshot.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < snapshot.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }
}