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
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = new ArrayList<>(rows);
        }

        public List<String> getRow(int index) {
            return rows.get(index);
        }

        public int getRowCount() {
            return rows.size();
        }

        public void addRow(List<String> row) {
            rows.add(row);
        }

        public void removeRow(int index) {
            rows.remove(index);
        }

        public void sort(Comparator<List<String>> comparator) {
            Collections.sort(rows, comparator);
        }

        public Sheet copy() {
            return new Sheet(new ArrayList<>(this.rows));
        }

        public static Sheet fromCSV(String csv) {
            String[] lines = csv.split("\r?\n");
            List<List<String>> rows = new ArrayList<>();
            for (String line : lines) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] cells = line.split(",", -1);
                rows.add(Arrays.asList(cells));
            }
            return new Sheet(rows);
        }

        public String toCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }

    static class Pipeline {
        private final Sheet sheet;
        private final List<Integer> selectedColumns = new ArrayList<>();
        private final List<Filter> filters = new ArrayList<>();
        private Integer sortByColumnIndex = null;
        private Integer sumColumnIndex = null;
        private boolean sumConfigured = false;

        public Pipeline(String csvText) {
            this.sheet = Sheet.fromCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns.clear();
            this.selectedColumns.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(new EqualsFilter(columnIndex, value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(new NonEmptyFilter(columnIndex));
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

        public Main.PipelineResult run() {
            Sheet processedSheet = applySelection(this.sheet.copy());
            processedSheet = applyFilters(processedSheet);
            if (sortByColumnIndex != null) {
                processedSheet.sort(Comparator.comparing(row -> row.get(sortByColumnIndex)));
            }
            double aggregateSum = sumConfigured ? computeSum(processedSheet, sumColumnIndex) : 0.0;
            return new Main.PipelineResult(processedSheet, aggregateSum);
        }

        private Sheet applySelection(Sheet sheet) {
            if (selectedColumns.isEmpty()) {
                return sheet;
            }
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : sheet.rows) {
                List<String> selectedRow = new ArrayList<>();
                for (Integer index : selectedColumns) {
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

        private Sheet applyFilters(Sheet sheet) {
            List<List<String>> filteredRows = new ArrayList<>(sheet.rows);
            for (Filter filter : filters) {
                for (int i = filteredRows.size() - 1; i >= 0; i--) {
                    if (!filter.apply(filteredRows.get(i))) {
                        filteredRows.remove(i);
                    }
                }
            }
            return new Sheet(filteredRows);
        }

        private double computeSum(Sheet sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet.rows) {
                try {
                    double value = Double.parseDouble(row.get(columnIndex));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        interface Filter {
            boolean apply(List<String> row);
        }

        static class EqualsFilter implements Filter {
            private final int columnIndex;
            private final String value;

            public EqualsFilter(int columnIndex, String value) {
                this.columnIndex = columnIndex;
                this.value = value;
            }

            @Override
            public boolean apply(List<String> row) {
                return columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value);
            }
        }

        static class NonEmptyFilter implements Filter {
            private final int columnIndex;

            public NonEmptyFilter(int columnIndex) {
                this.columnIndex = columnIndex;
            }

            @Override
            public boolean apply(List<String> row) {
                return columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty();
            }
        }
    }

    static class PipelineResult {
        private final Sheet sheet;
        private final double aggregateSum;

        public PipelineResult(Sheet sheet, double aggregateSum) {
            this.sheet = sheet;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return sheet.getRowCount();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return sheet.toCSV();
        }
    }
}