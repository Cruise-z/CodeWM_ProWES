import java.util.ArrayList;
import java.util.Arrays;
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
        // A01
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // A02
        return new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    private static Sheet parseCSV(String csvText) {
        String[] lines = csvText.trim().split("\\r?\\n");
        List<List<String>> rows = new ArrayList<>();
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            rows.add(Arrays.asList(cells));
        }
        return new Sheet(rows);
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : sheet.rows) {
            for (int i = 0; i < row.size(); i++) {
                sb.append(row.get(i));
                if (i < row.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    private static Sheet selectColumns(Sheet sheet, int[] indices) {
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    newRow.add(row.get(index));
                } else {
                    throw new IndexOutOfBoundsException("Index " + index + " is out of range.");
                }
            }
            selectedRows.add(newRow);
        }
        return new Sheet(selectedRows);
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (row.size() > col && row.get(col).equals(value)) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (row.size() > col && !row.get(col).isEmpty()) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.rows);
        Comparator<List<String>> comparator = Comparator.comparing(
                row -> row.size() > col ? row.get(col) : "",
                String::compareTo
        );
        sortedRows.sort(comparator);
        return new Sheet(sortedRows);
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.rows) {
            if (row.size() > col) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }
        return sum;
    }

    public static class Sheet {
        public List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = null;
        private Integer columnIndexToAggregate = null;

        public Pipeline(String csvText) {
            // A03
            Sheet sheet = parseCSV(csvText);
            this.rows = new ArrayList<>(sheet.rows);
        }

        public Pipeline selectColumns(int... indices) {
            // A04
            this.selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            // A05
            Sheet sheet = new Sheet(this.rows);
            Sheet filteredSheet = filterEquals(sheet, columnIndex, value);
            this.rows = filteredSheet.rows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            // A06
            Sheet sheet = new Sheet(this.rows);
            Sheet filteredSheet = filterNonEmpty(sheet, columnIndex);
            this.rows = filteredSheet.rows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            // A07
            Sheet sheet = new Sheet(this.rows);
            Sheet sortedSheet = sortBy(sheet, columnIndex);
            this.rows = sortedSheet.rows;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            // A08
            this.columnIndexToAggregate = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // A09
            if (selectedIndices != null) {
                Sheet sheet = new Sheet(this.rows);
                this.rows = selectColumns(sheet, selectedIndices).rows;
            }

            Sheet processedSheet = new Sheet(this.rows);
            if (columnIndexToAggregate != null) {
                double sum = sumColumn(processedSheet, columnIndexToAggregate);
                return new PipelineResult(processedSheet, sum);
            }
            return new PipelineResult(processedSheet, 0.0);
        }
    }

    public static class PipelineResult {
        private List<List<String>> rowsSnapshot;
        private int filteredCount;
        private double aggregateSum;

        public PipelineResult(Sheet processedSheet, double sum) {
            this.rowsSnapshot = new ArrayList<>(processedSheet.rows);
            this.filteredCount = this.rowsSnapshot.size();
            if (this.filteredCount > 0 && this.rowsSnapshot.get(0).size() > 0) {
                this.filteredCount -= 1; // Exclude header
            }
            this.aggregateSum = sum;
        }

        public int getFilteredCount() {
            // A10
            return filteredCount;
        }

        public double getAggregateSum() {
            // A11
            return aggregateSum;
        }

        public String getExportCSV() {
            // A12
            Sheet snapshotSheet = new Sheet(this.rowsSnapshot);
            return exportCSV(snapshotSheet);
        }
    }
}