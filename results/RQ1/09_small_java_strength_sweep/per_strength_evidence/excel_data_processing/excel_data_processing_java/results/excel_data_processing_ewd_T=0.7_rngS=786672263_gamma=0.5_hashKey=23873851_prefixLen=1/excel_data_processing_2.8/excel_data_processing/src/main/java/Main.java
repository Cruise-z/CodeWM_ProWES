import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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

    public static void main(String[] args) {
        // Run the demo pipeline
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        List<List<String>> rows = new ArrayList<>();
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            String[] cells = line.split(",", -1);
            rows.add(new ArrayList<>(Arrays.asList(cells)));
        }
        return new Sheet(rows);
    }

    private static String exportCSV(Sheet sheet) {
        List<String> lines = new ArrayList<>();
        for (List<String> row : sheet.getRows()) {
            lines.add(String.join(",", row));
        }
        return String.join("\n", lines);
    }

    private static Sheet selectColumns(Sheet sheet, int[] indices) {
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.getRows()) {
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
        return new Sheet(selectedRows);
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.getRows()) {
            if (row.size() > col && (row.get(col).equals(value))) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.getRows()) {
            if (row.size() > col && !(row.get(col).isEmpty())) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.getRows());
        Collections.sort(sortedRows, new Comparator<List<String>>() {
            public int compare(List<String> row1, List<String> row2) {
                String cell1 = row1.size() > col ? row1.get(col) : "";
                String cell2 = row2.size() > col ? row2.get(col) : "";
                return cell1.compareTo(cell2);
            }
        });
        return new Sheet(sortedRows);
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.getRows()) {
            if (row.size() > col && !row.get(col).isEmpty()) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }
        return sum;
    }

    static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = new ArrayList<>(rows);
        }

        public List<List<String>> getRows() {
            return new ArrayList<>(this.rows);
        }
    }

    static class Pipeline {
        private final Sheet initialSheet;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;
        private final List<Integer> selectedColumns = new ArrayList<>();
        private final List<Filter> filters = new ArrayList<>();
        private Integer sortByColumnIndex = null;

        public Pipeline(String csvText) {
            this.initialSheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            selectedColumns.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filters.add(new EqualsFilter(columnIndex, value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filters.add(new NonEmptyFilter(columnIndex));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumnIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            this.sumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            Sheet sheet = new Sheet(initialSheet.getRows());

            if (!selectedColumns.isEmpty()) {
                sheet = selectColumns(sheet, selectedColumns.stream().mapToInt(i -> i).toArray());
            }

            for (Filter filter : filters) {
                sheet = filter.apply(sheet);
            }

            if (sortByColumnIndex != null) {
                sheet = sortBy(sheet, sortByColumnIndex);
            }

            double aggregateSum = sumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String csvSnapshot = exportCSV(sheet);
            int filteredCount = sheet.getRows().size();

            return new PipelineResult(filteredCount, aggregateSum, csvSnapshot);
        }

        interface Filter {
            Sheet apply(Sheet sheet);
        }

        static class EqualsFilter implements Filter {
            private final int columnIndex;
            private final String value;

            public EqualsFilter(int columnIndex, String value) {
                this.columnIndex = columnIndex;
                this.value = value;
            }

            public Sheet apply(Sheet sheet) {
                return filterEquals(sheet, columnIndex, value);
            }
        }

        static class NonEmptyFilter implements Filter {
            private final int columnIndex;

            public NonEmptyFilter(int columnIndex) {
                this.columnIndex = columnIndex;
            }

            public Sheet apply(Sheet sheet) {
                return filterNonEmpty(sheet, columnIndex);
            }
        }
    }

    static class PipelineResult {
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
}