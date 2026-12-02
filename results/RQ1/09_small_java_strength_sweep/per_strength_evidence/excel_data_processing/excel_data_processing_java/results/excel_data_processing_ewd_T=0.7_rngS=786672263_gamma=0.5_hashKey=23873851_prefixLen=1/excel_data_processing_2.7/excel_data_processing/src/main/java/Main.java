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
            @Override
            public int compare(List<String> o1, List<String> o2) {
                String s1 = (o1.size() > col) ? o1.get(col) : "";
                String s2 = (o2.size() > col) ? o2.get(col) : "";
                return s1.compareTo(s2);
            }
        });
        return new Sheet(sortedRows);
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.getRows()) {
            if (row.size() > col) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    sum += value;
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
        private final Sheet sheet;
        private boolean hasSelectedColumns = false;
        private boolean hasSorted = false;
        private boolean hasAggregated = false;
        private int[] selectedColumnsIndices = null;
        private int aggregationColumnIndex = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumnsIndices = Arrays.copyOf(indices, indices.length);
            this.hasSelectedColumns = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet.setRows(filterEquals(this.sheet, columnIndex, value).getRows());
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet.setRows(filterNonEmpty(this.sheet, columnIndex).getRows());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet.setRows(sortBy(this.sheet, columnIndex).getRows());
            this.hasSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregationColumnIndex = columnIndex;
            this.hasAggregated = true;
            return this;
        }

        public PipelineResult run() {
            if (hasSelectedColumns) {
                this.sheet.setRows(selectColumns(this.sheet, selectedColumnsIndices).getRows());
            }
            if (hasSorted) {
                this.sheet.setRows(sortBy(this.sheet, this.selectedColumnsIndices[this.aggregationColumnIndex]).getRows());
            }
            double aggregateSum = (hasAggregated) ? sumColumn(this.sheet, this.aggregationColumnIndex) : 0.0;
            return new PipelineResult(this.sheet, aggregateSum);
        }

        private void setRows(List<List<String>> rows) {
            this.sheet.getRows().clear();
            this.sheet.getRows().addAll(rows);
        }
    }

    static class PipelineResult {
        private final Sheet sheet;
        private final double aggregateSum;

        public PipelineResult(Sheet sheet, double aggregateSum) {
            this.sheet = new Sheet(sheet.getRows());
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return this.sheet.getRows().size();
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(this.sheet);
        }
    }
}