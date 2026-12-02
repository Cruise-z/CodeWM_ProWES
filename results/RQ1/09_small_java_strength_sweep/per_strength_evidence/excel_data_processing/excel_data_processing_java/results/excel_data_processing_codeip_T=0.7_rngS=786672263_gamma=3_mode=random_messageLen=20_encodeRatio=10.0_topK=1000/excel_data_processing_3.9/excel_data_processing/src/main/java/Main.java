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
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    newRow.add(row.get(index));
                } else {
                    throw new IndexOutOfBoundsException("Index " + index + " is out of bounds");
                }
            }
            result.add(newRow);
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
        sheet.rows.sort(Comparator.comparing(sheet::getValueAt));
        return sheet;
    }

    private static Sheet filterRows(final Sheet sheet, final RowPredicate predicate) {
        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < sheet.getRowCount(); i++) {
            if (predicate.test(i)) {
                result.add(sheet.rows.get(i));
            }
        }
        return new Sheet(result);
    }

    private static double sumColumn(final Sheet sheet, final int col) {
        double sum = 0.0;
        for (int i = 1; i < sheet.getRowCount(); i++) { // skip header
            String value = sheet.getValue(i, col);
            try {
                sum += Double.parseDouble(value);
            } catch (NumberFormatException ignored) {
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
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
        boolean test(int row);
    }

    private static class Sheet {
        List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public int getRowCount() {
            return rows.size();
        }

        public int getColumnCount(int row) {
            if (row >= 0 && row < rows.size()) {
                return rows.get(row).size();
            }
            throw new IndexOutOfBoundsException("Row " + row + " is out of bounds");
        }

        public String getValue(int row, int col) {
            if (row >= 0 && row < rows.size() && col >= 0 && col < rows.get(row).size()) {
                return rows.get(row).get(col);
            }
            throw new IndexOutOfBoundsException("Index [" + row + "," + col + "] is out of bounds");
        }

        public String getValueAt(int row, int col) {
            if (row >= 0 && row < rows.size() && col >= 0 && col < rows.get(row).size()) {
                return getValue(row, col);
            }
            return "";
        }
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = null;
        private Integer[] sumColumnIndex = new Integer[1];
        private List<FilterAction> filters = new ArrayList<>();

        public Pipeline(final String csvText) {
            Sheet parsed = parseCSV(csvText);
            if (parsed.rows.size() > 0) {
                this.rows = new ArrayList<>(parsed.rows);
                this.sumColumnIndex[0] = null; // Initialize sumColumnIndex
            }
        }

        public Pipeline selectColumns(int... indices) {
            if (this.selectedIndices == null) {
                this.selectedIndices = indices;
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filters.add(row -> value.equals(this.rows.get(row).get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filters.add(row -> !"".equals(this.rows.get(row).get(columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Comparator<Integer> comparator = Comparator.comparing((Integer row) -> this.rows.get(row).get(columnIndex))
                                                   .thenComparingInt(Integer::intValue);
            Integer[] rowIndices = new Integer[this.rows.size()];
            for (int i = 0; i < rowIndices.length; i++) {
                rowIndices[i] = i;
            }
            Arrays.sort(rowIndices, comparator);

            // Reconstruct the rows list based on the sorted indices
            List<List<String>> sortedRows = new ArrayList<>();
            for (int index : rowIndices) {
                sortedRows.add(this.rows.get(index));
            }
            this.rows = sortedRows;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex >= 0) {
                this.sumColumnIndex[0] = columnIndex;
            }
            return this;
        }

        public PipelineResult run() {
            // Step 1: Select columns, if any
            if (selectedIndices != null) {
                List<List<String>> temp = new ArrayList<>();
                for (List<String> row : rows) {
                    List<String> newRow = new ArrayList<>();
                    for (int index : selectedIndices) {
                        newRow.add(row.get(index));
                    }
                    temp.add(newRow);
                }
                this.rows = temp;
            }

            // Step 2: Apply filters
            for (FilterAction filter : filters) {
                this.rows.removeIf(row -> !filter.apply(rows.indexOf(row), this.rows));
            }

            // Step 3 & 4 are handled in sortBy
            // Step 5: Calculate aggregate sum if required
            double aggSum = sumColumnIndex[0] != null ? sumColumn(new Sheet(this.rows), sumColumnIndex[0]) : 0.0;

            // Return result with filtered count, aggregated sum and CSV snapshot
            String filteredCsv = exportCSV(new Sheet(this.rows));
            return new PipelineResult(this.rows.size() - 1, aggSum, filteredCsv);
        }

        @FunctionalInterface
        interface FilterAction {
            boolean apply(int row, List<List<String>> rows);
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV;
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
    }
}