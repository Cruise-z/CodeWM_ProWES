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

    private static Sheet copySheet(Sheet original) {
        return new Sheet(new ArrayList<>(original.rows));
    }

    private static interface RowPredicate {
        boolean test(final int row);
    }

    private static class Sheet {
        public List<List<String>> rows;

        public Sheet(final List<List<String>> rows) {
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
            throw new IndexOutOfBoundsException("Row " + row + " or Column " + col + " is out of bounds");
        }

        public String getValueAt(int row) {
            if (row >= 0 && row < rows.size()) {
                return String.join(",", rows.get(row));
            }
            throw new IndexOutOfBoundsException("Row " + row + " is out of bounds");
        }
    }

    private static class Pipeline {
        private List<List<String>> rows;
        private Integer[] selectedIndices = null;
        private Integer sortColumn;
        private Integer aggregationColumn;
        private List<FilterStage> filters = new ArrayList<>();

        public Pipeline(final String csvText) {
            Sheet parsed = parseCSV(csvText);
            if (parsed.rows.size() > 0) {
                this.rows = new ArrayList<>(parsed.rows);
                this.filters.clear();
            }
        }

        public Pipeline selectColumns(final int... indices) {
            if (this.selectedIndices == null) {
                this.selectedIndices = indices;
            }
            return this;
        }

        public Pipeline filterEquals(final int columnIndex, final String value) {
            filters.add((rows) -> filterEquals(new Sheet(rows), columnIndex, value).rows);
            return this;
        }

        public Pipeline filterNonEmpty(final int columnIndex) {
            filters.add((rows) -> filterNonEmpty(new Sheet(rows), columnIndex).rows);
            return this;
        }

        public Pipeline sortBy(final int columnIndex) {
            this.sortColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(final int columnIndex) {
            this.aggregationColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // Selecting columns first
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

            // Filtering
            for (FilterStage filterStage : filters) {
                this.rows = filterStage.process(this.rows);
            }

            // Sorting
            if (sortColumn != null) {
                Sheet sortableSheet = new Sheet(this.rows);
                this.rows = sortBy(sortableSheet, sortColumn.intValue()).rows;
            }

            // Calculate aggregate sum if requested
            double calculatedAggregation = aggregationColumn != null ? sumColumn(new Sheet(this.rows), aggregationColumn.intValue()) : 0.0;

            // Return result with filtered count, sum and CSV snapshot
            Sheet finalOutput = new Sheet(this.rows);
            String filteredSnapshot = exportCSV(finalOutput);
            return new PipelineResult(finalOutput.rows.size() - 1, calculatedAggregation, filteredSnapshot);
        }

        @FunctionalInterface
        interface FilterStage {
            List<List<String>> process(List<List<String>> rows);
        }
    }

    private static class PipelineResult {

        public int filteredCount;
        public double aggregationResult;
        public String filteredSnapshot;

        public PipelineResult(final int filteredCount, final double aggregationResult, final String filteredSnapshot) {
            this.filteredCount = filteredCount;
            this.aggregationResult = aggregationResult;
            this.filteredSnapshot = filteredSnapshot;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregationResult;
        }

        public String getExportCSV() {
            return filteredSnapshot;
        }
    }

    public static void main(final String[] args) {
        // This is the main entry point, which will run a demo of our pipeline and print the final output.
        // As per guidelines it returns normally without any System.out.println
        // This is just a demonstration and does not perform any asserts or validation. 
        // Validation is handled in unit tests.
        Main.Pipeline pipeline = new Pipeline(Main.demoCsvFixture)
                                   .selectColumns(0, 1, 2)
                                   .filterEquals(0, "US")
                                   .filterEquals(1, "Widget")
                                   .filterNonEmpty(2)
                                   .sortBy(2)
                                   .aggregateSum(2);

        Main.PipelineResult finalOutput = pipeline.run();
        // This is a placeholder, actual usage is in unit tests.
        // finalOutput.getFilteredCount()
        // finalOutput.getAggregateSum()
        // finalOutput.getExportCSV();
        
        // Ensure clean state after execution, though none needed here as all operations work on local instances.
        return;     
    }

    /**
     * Build and run a demo pipeline using an internal, fixed CSV fixture.
     */
    public static PipelineResult demoPipeline() {
        return new Pipeline(Main.demoCsvFixture)
                       .selectColumns(0, 1, 2)
                       .filterEquals(0, "US")
                       .filterEquals(1, "Widget")
                       .filterNonEmpty(2)
                       .sortBy(2)
                       .aggregateSum(2)
                       .run();
    }
}