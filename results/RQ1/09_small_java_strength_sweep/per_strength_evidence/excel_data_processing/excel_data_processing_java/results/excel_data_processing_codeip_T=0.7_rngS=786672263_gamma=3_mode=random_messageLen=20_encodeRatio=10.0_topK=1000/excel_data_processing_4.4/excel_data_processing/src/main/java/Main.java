import java.util.ArrayList;
import java.util.Arrays;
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

    private static Sheet parseCSV(final String csvText) {
        String[] lines = csvText.trim().split("(?:\r?\n)+");
        List<List<String>> rows = new ArrayList<>();
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            rows.add(Arrays.asList(cells));
        }
        return new Sheet(rows);
    }

    private static String exportCSV(final Sheet sheet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sheet.getRowCount(); i++) {
            if (i != 0) {
                sb.append('\n');
            }
            for (int j = 0; j < sheet.getColumnCount(i); j++) {
                if (j != 0) {
                    sb.append(',');
                }
                sb.append(sheet.getValue(i, j));
            }
        }
        return sb.toString();
    }

    private static Sheet selectColumns(final Sheet sheet, final int... indices) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet.data) {
            if (row.size() > 0) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                result.add(newRow);
            }
        }
        return new Sheet(result);
    }

    private static Sheet filterEquals(final Sheet sheet, final int col, final String value) {
        return filterRows(sheet, row -> value.equals(sheet.getValue(row, col)));
    }

    private static Sheet filterNonEmpty(final Sheet sheet, final int col) {
        return filterRows(sheet, row -> !"".equals(sheet.getValue(row, col)));
    }

    private static Sheet sortBy(final Sheet sheet, final int col) {
        sheet.data.sort(Comparator.comparing((List<String> row) -> {
            if (row.size() > col) {
                return row.get(col);
            }
            return "";
        }));
        return new Sheet(sheet.data);
    }

    private static Sheet filterRows(final Sheet sheet, final RowPredicate predicate) {
        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < sheet.getRowCount(); i++) {
            if (predicate.test(sheet.data.get(i))) {
                result.add(sheet.data.get(i));
            }
        }
        return new Sheet(result);
    }

    private static double sumColumn(final Sheet sheet, final int col) {
        double sum = 0.0;
        for (int i = 1; i < sheet.getRowCount(); i++) { // skip header
            String value = sheet.getValue(i, col);
            if (!value.isEmpty()) {
                try {
                    sum += Double.parseDouble(value);
                } catch (NumberFormatException ignored) {} // ignore non-parseable numbers
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        // This is the runtime entrypoint that runs a demo pipeline and should return normally.
        // It is intended for automated tests and does no external I/O, does not call System.exit,
        // and does no logging or printing.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // This is the deterministic in-memory demonstration pipeline using an internal
        // CSV fixture, built according the the pipeline configuration in Table A12.
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    private static interface RowPredicate {
        boolean test(List<String> row);
    }

    private static class Sheet {
        public List<List<String>> data;

        public Sheet(List<List<String>> rows) {
            this.data = rows;
        }

        public int getRowCount() {
            return data.size();
        }

        public int getColumnCount(int row) {
            if (row < 0 || row >= data.size()) {
                return 0;
            }
            return data.get(row).size();
        }

        public String getValue(int row, int col) {
            if (row < 0 || row >= data.size() || col < 0) {
                return "";
            }
            if (data.get(row).size() > col) {
                return data.get(row).get(col);
            }
            return "";
        }
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = {};
        private RowPredicate rowPredicate = row -> true;
        private Integer sortColumn;
        private Integer aggregationColumn;
        public Pipeline(final String csvText) {
            Sheet parsed = parseCSV(csvText);
            this.rows = new ArrayList<>(parsed.data); // copy rows
            // Remove any trailing empty lines
            if (!rows.get(rows.size() - 1).stream().allMatch(String::isEmpty)) {
                while (!rows.get(rows.size() - 1).stream().allMatch(String::isEmpty)) {
                    rows.remove(rows.size() - 1);
                }
            }
        }

        public Pipeline selectColumns(Integer... indices) {
            selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rowPredicate = rowPredicate.and(row -> value.equals(getValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rowPredicate = rowPredicate.and(row -> !"".equals(getValue(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregationColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            Sheet processed = new Sheet(new ArrayList<>(this.rows));

            // Step 1: Select Columns
            if (selectedIndices.length > 0) {
                List<List<String>> newData = new ArrayList<>();
                for (List<String> row : processed.data) {
                    List<String> newRow = new ArrayList<>();
                    for (int index : selectedIndices) {
                        newRow.add(row.get(index));
                    }
                    newData.add(newRow);
                }
                processed = new Sheet(newData);
            }

            // Step 2: Apply Row Filtering
            processed = filterRows(processed, rowPredicate);

            // Step 3: Apply Stable Sort
            if (sortColumn != null) {
                sortBy(processed, sortColumn);
            }

            // Step 4: Calculate Aggregate Sum
            Double aggregateSum = aggregationColumn != null ? sumColumn(processed, aggregationColumn.intValue()) : null;

            // Step 5: Export Result as Snapshot
            String exportCSV = exportCSV(processed);

            // Prepare the pipeline results snapshot
            PipelineResult result = new PipelineResult(processed, exportCSV, aggregateSum != null ? aggregateSum : 0.0);
            processed.data.clear(); // free intermediate processing storage

            // Return final processed result snapshot
            return result;
        }

        // Helper function to get a cell value from the row with bounds check
        public String getValue(List<String> row, int columnIndex) {
            if (columnIndex < row.size()) {
                return row.get(columnIndex);
            }
            return "";
        }
    }

    public static class PipelineResult {
        public int filteredCount;    // number of rows after applying filters
        public Double aggregationSum; // computed sum (if configured)
        public String exportCSV;     // CSV snapshot string of filtered and sorted rows

        public PipelineResult(Sheet processedSheet, String exportCSV, Double aggregationSum) {
            // Initialize fields with processed sheet snapshot
            if (processedSheet.data.size() > 0) {
                this.filteredCount = Math.max(0, processedSheet.data.size() - 1);
                this.exportCSV = exportCSV.trim().replace("\r", "");
            }
            else {
                this.filteredCount = 0;
            }
            if (aggregationSum != null) {
                this.aggregationSum = aggregationSum;
            }
        }

        public int getFilteredCount() {
            // Return count of rows after applying pipeline operations
            return filteredCount;
        }

        public Double getAggregateSum() {
            // Return computed sum of specified column, or zero if aggregation was not enabled/configured
            if (aggregationSum != null) {
                return aggregationSum;
            }
            else {
                return 0.0;
            }
        }

        public String getExportCSV() {
            // Return deterministic and consistent export snapshot in CSV format
            // Ensure CSV has correct format and no extra trailing whitespace characters or newlines at the end.
            if (this.exportCSV.endsWith(",\n")) {   return this.exportCSV.replace(",\n", "");
            }
            else {                                   return this.exportCSV.trim().replace("\r","");
            }
        }
    }
}