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

    public static Main.PipelineResult demoPipeline() {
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
        private final List<List<String>> rows;
        private final List<Integer> selectedIndices = new ArrayList<>();
        private final List<Integer> filterEqualIndices = new ArrayList<>();
        private final List<String> filterEqualValues = new ArrayList<>();
        private final List<Integer> filterNonEmptyIndices = new ArrayList<>();
        private Integer sortIndex = null;
        private Integer sumIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int index : indices) {
                selectedIndices.add(index);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filterEqualIndices.add(columnIndex);
            filterEqualValues.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filterNonEmptyIndices.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredRows = applySelection(rows);

            // Apply equal filters
            for (int i = 0; i < filterEqualIndices.size(); i++) {
                int col = filterEqualIndices.get(i);
                String value = filterEqualValues.get(i);
                filteredRows = filterEquals(filteredRows, col, value);
            }

            // Apply non-empty filters
            for (int col : filterNonEmptyIndices) {
                filteredRows = filterNonEmpty(filteredRows, col);
            }

            // Sort
            if (sortIndex != null) {
                filteredRows = sortBy(filteredRows, sortIndex);
            }

            // Aggregate sum
            double aggregateSum = 0.0;
            if (sumIndex != null) {
                aggregateSum = sumColumn(filteredRows, sumIndex);
            }

            return new PipelineResult(filteredRows, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> rows = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",", -1);
                    rows.add(Arrays.asList(cells));
                }
            }
            // Drop only trailing empty line(s)
            if (!rows.isEmpty() && rows.get(rows.size() - 1).isEmpty()) {
                rows.remove(rows.size() - 1);
            }
            return rows;
        }

        private List<List<String>> applySelection(List<List<String>> rows) {
            if (selectedIndices.isEmpty()) {
                return rows;
            }
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selectedCells = new ArrayList<>();
                for (int index : selectedIndices) {
                    if (index >= 0 && index < row.size()) {
                        selectedCells.add(row.get(index));
                    } else {
                        selectedCells.add("");
                    }
                }
                selectedRows.add(selectedCells);
            }
            return selectedRows;
        }

        private List<List<String>> filterEquals(List<List<String>> rows, int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && value.equals(row.get(columnIndex))) {
                    filteredRows.add(row);
                }
            }
            return filteredRows;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> rows, int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            return filteredRows;
        }

        private List<List<String>> sortBy(List<List<String>> rows, int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    if (row1.size() <= columnIndex || row2.size() <= columnIndex) {
                        return 0; // Treat missing cells as empty strings
                    }
                    return row1.get(columnIndex).compareTo(row2.get(columnIndex));
                }
            });
            return rows;
        }

        private double sumColumn(List<List<String>> rows, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                if (row.size() > columnIndex) {
                    try {
                        double value = Double.parseDouble(row.get(columnIndex));
                        sum += value;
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
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }
}