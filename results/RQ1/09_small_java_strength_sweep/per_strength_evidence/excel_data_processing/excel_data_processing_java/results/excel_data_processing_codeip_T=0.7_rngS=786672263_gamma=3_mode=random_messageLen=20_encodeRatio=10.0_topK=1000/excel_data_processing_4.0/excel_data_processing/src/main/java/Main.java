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
        double totalSum = 0.0;
        for (int i = 0; i < sheet.getRowCount(); i++) {
            String value = sheet.getValue(i, col);
            try {
                totalSum += Double.parseDouble(value);
            } catch (NumberFormatException ignored) {
            }
        }
        return totalSum;
    }

    private static Sheet copySheet(Sheet sheet) {
        return new Sheet(new ArrayList<>(sheet.rows));
    }

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        return new Pipeline(copySheet(parseCSV(demoCsvFixture)))
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2)
            .run();
    }

    interface RowPredicate {
        boolean test(final int rowIndex);
    }

    static class Sheet {
        List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public int getRowCount() {
            return rows.size();
        }

        public int getColumnCount(int row) {
            if (row < 0 || row >= rows.size()) {
                return 0;
            }
            return rows.get(row).size();
        }

        public String getValue(int row, int col) {
            if (row < 0 || row >= rows.size() || col < 0) {
                return "";
            }
            List<String> rowList = rows.get(row);
            if (col >= rowList.size()) {
                return "";
            }
            return rowList.get(col);
        }

        public String getValueAt(int row) {
            if (row < 0 || row >= rows.size() || getColumnCount(row) <= 0) {
                return "";
            }
            return getValue(row, 0);
        }
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = {};
        private RowPredicate combinedPredicate = rowIndex -> true;
        private Integer sortColumn;
        private Integer sumColumn;
        private String header;

        public Pipeline(final String csvText) {
            Sheet parsed = parseCSV(csvText);
            header = parsed.getValue(0, 0) + "," + parsed.getValue(0, 1) + "," + parsed.getValue(0, 2);
            rows = new ArrayList<>(parsed.rows.subList(1, parsed.getRowCount()));
        }

        public Pipeline selectColumns(final int... indices) {
            selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(final int columnIndex, final String value) {
            combinePredicate(rowIndex -> value.equals(getValue(rowIndex, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(final int columnIndex) {
            combinePredicate(rowIndex -> !"".equals(getValue(rowIndex, columnIndex)));
            return this;
        }

        public Pipeline sortBy(final int columnIndex) {
            if (sortColumn != null) {
                throw new IllegalStateException("Cannot sort twice.");
            }
            sortColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(final int columnIndex) {
            if (sumColumn != null) {
                throw new IllegalStateException("Cannot aggregate sum twice.");
            }
            sumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            applySelectedColumns();

            // Filtering
            applyFilters();

            // Sorting
            if (sortColumn != null) {
                final Integer sortColFinal = this.sortColumn;
                this.rows.sort(Comparator.comparing((List<String> row) ->
                    getValue(this.rows.indexOf(row), sortColFinal)));
            }

            // Export CSV snapshot
            String exportCSV = header + "\n" + exportCSV(new Sheet(this.rows));

            // Compute aggregate (if configured)
            double aggregateSumVal = sumColumn != null ? sumColumn(new Sheet(this.rows), this.sumColumn.intValue()) : 0.0;

            // Return result with filtered count, sum and CSV snapshot
            return new PipelineResult(this.rows.size(), aggregateSumVal, exportCSV);

        }

        void combinePredicate(RowPredicate nextPredicate) {
            if (nextPredicate == null) {
                return; // Should never happen
            }
            if (this.combinedPredicate == null) {
                this.combinedPredicate = rowIndex -> true;
            }
            PredicateAnd oldPredicate = this.combinedPredicate instanceof PredicateAnd
                    ? (PredicateAnd) this.combinedPredicate : new PredicateAnd(this.combinedPredicate);
            oldPredicate.andWith(nextPredicate);
            this.combinedPredicate = oldPredicate;
        }

        void applyFilters() {
            if (this.combinedPredicate == null) {
                return; // Should never happen
            }
            if (!(this.combinedPredicate instanceof PredicateAnd)) {
                this.rows.removeIf(rowIndex -> !this.combinedPredicate.test(rowIndex));
            }
        }

        void applySelectedColumns() {
            if (selectedIndices.length == 0) {
                return; // All columns selected already
            }
            for (int i = rows.size() - 1; i >= 0; i--) { // Iterate backwards for concurrent modification safety
                List<String> row = rows.get(i);
                List<String> newRow = new ArrayList<>();
                for (int index : selectedIndices) {
                    if (row.size() > index && index >= 0) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                this.rows.set(i, newRow);
            }
        }

        String getValue(int row, int col) {
            if (row < 0 || row >= rows.size() || col >= selectedIndices.length) {
                return "";
            }
            if (selectedIndices[col] >= rows.get(row).size()) {
                return "";
            }
            if (selectedIndices[col] < 0) {
                return "";
            }
            return rows.get(row).get(selectedIndices[col]);
        }

        class PredicateAnd implements RowPredicate {

            private RowPredicate combined;

            PredicateAnd(RowPredicate combined) {
                this.combined = combined;
            }

            void andWith(RowPredicate nextPredicate) {
                this.combined = rowIndex -> this.combined.test(rowIndex) && nextPredicate.test(rowIndex);
            }

            @Override
            public boolean test(final int rowIndex) {
                return combined.test(rowIndex);
            }
        }
    }

    public static class PipelineResult {

        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(final int filteredCount, final double aggregateSum, final String exportCSV) {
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