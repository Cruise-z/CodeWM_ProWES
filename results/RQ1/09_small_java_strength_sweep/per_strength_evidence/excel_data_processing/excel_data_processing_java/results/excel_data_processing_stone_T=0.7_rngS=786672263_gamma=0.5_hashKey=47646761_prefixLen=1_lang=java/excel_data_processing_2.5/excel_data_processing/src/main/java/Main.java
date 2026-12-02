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
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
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
            this.rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= this.rows.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of bounds.");
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= this.rows.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of bounds.");
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= this.rows.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of bounds.");
            }
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    return row1.get(columnIndex).compareTo(row2.get(columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= this.rows.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of bounds.");
            }
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? sumColumn(this.rows, this.sumColumnIndex) : 0.0;
            String csvSnapshot = exportCSV(this.rows);
            return new PipelineResult(filteredCount, aggregateSum, csvSnapshot);
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvSnapshot;

        public PipelineResult(int filteredCount, double aggregateSum, String csvSnapshot) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvSnapshot = csvSnapshot;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvSnapshot;
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csvText.split("(?<!\\r)\\n");
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            String[] cells = line.split(",", -1);
            rows.add(Arrays.asList(cells));
        }
        return rows;
    }

    private static String exportCSV(List<List<String>> sheet) {
        List<String> csvLines = new ArrayList<>();
        for (List<String> row : sheet) {
            StringBuilder lineBuilder = new StringBuilder();
            for (int i = 0; i < row.size(); i++) {
                lineBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    lineBuilder.append(",");
                }
            }
            csvLines.add(lineBuilder.toString());
        }
        return String.join("\n", csvLines);
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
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