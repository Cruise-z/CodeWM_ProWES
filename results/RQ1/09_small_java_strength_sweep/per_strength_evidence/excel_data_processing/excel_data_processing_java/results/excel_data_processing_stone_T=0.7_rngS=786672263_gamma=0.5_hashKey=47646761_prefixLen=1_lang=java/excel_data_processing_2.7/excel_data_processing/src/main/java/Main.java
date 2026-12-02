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
            String[] lines = csvText.trim().split("\r?\n");
            for (String line : lines) {
                rows.add(Arrays.asList(line.split(",", -1)));
            }
            return rows.subList(0, rows.size() - 1); // Drop last empty line if present
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    sb.append(row.get(i));
                    if (i < row.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append('\n');
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove trailing newline
            }
            return sb.toString();
        }

        private List<List<String>> applySelection(List<List<String>> sheet) {
            if (selectedIndices.isEmpty()) {
                return sheet;
            }
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : selectedIndices) {
                    if (index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            return selectedSheet;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > col && value.equals(row.get(col))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > col && !row.get(col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Comparator<List<String>> comparator = (row1, row2) -> {
                String cell1 = row1.get(col);
                String cell2 = row2.get(col);
                return cell1.compareTo(cell2);
            };
            Collections.sort(sheet, comparator);
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (row.size() > col) {
                    try {
                        double value = Double.parseDouble(row.get(col));
                        sum += value;
                    } catch (NumberFormatException ignored) {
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
            return new Pipeline("").exportCSV(rows);
        }
    }
}