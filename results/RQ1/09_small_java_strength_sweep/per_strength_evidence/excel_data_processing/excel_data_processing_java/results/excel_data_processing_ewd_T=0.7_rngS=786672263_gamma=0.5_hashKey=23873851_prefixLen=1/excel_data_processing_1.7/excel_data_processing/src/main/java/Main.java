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
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (int i = 0; i < lines.length - 1 || i == 0 && lines.length == 1; i++) {
            String line = lines[i];
            String[] cells = line.split(",", -1);
            rows.add(Arrays.asList(cells));
        }
        return new Sheet(rows);
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (int i = 0; i < sheet.rows.size(); i++) {
            List<String> row = sheet.rows.get(i);
            for (int j = 0; j < row.size(); j++) {
                csvBuilder.append(row.get(j));
                if (j < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            if (i < sheet.rows.size() - 1) {
                csvBuilder.append("\n");
            }
        }
        return csvBuilder.toString();
    }

    private static Sheet selectColumns(Sheet sheet, int[] indices) {
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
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
        for (List<String> row : sheet.rows) {
            if (row.size() > col && (row.get(col).equals(value) || row.get(col).isEmpty() && value.isEmpty())) {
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
        Collections.sort(sortedRows, Comparator.comparing(row -> row.size() > col ? row.get(col) : ""));
        return new Sheet(sortedRows);
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.rows) {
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
        List<List<String>> rows;

        Sheet(List<List<String>> rows) {
            this.rows = rows;
        }
    }

    static class Pipeline {
        private Sheet sheet;
        private boolean hasSelectedColumns = false;
        private boolean hasSorted = false;
        private int[] selectedIndices;
        private int? aggregateColumnIndex = null;

        Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = indices;
            this.hasSelectedColumns = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = sortBy(this.sheet, columnIndex);
            this.hasSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (this.hasSelectedColumns) {
                this.sheet = selectColumns(this.sheet, this.selectedIndices);
            }
            if (this.aggregateColumnIndex != null) {
                double aggregateSum = sumColumn(this.sheet, this.aggregateColumnIndex);
                return new PipelineResult(this.sheet, aggregateSum);
            }
            return new PipelineResult(this.sheet);
        }
    }

    static class PipelineResult {
        private final Sheet sheet;
        private final double aggregateSum;

        PipelineResult(Sheet sheet) {
            this(sheet, 0.0);
        }

        PipelineResult(Sheet sheet, double aggregateSum) {
            this.sheet = sheet;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return this.sheet.rows.size();
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(this.sheet);
        }
    }
}