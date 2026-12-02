import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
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
        Pipeline pipeline = new Pipeline(demoCsvFixture)
            .selectColumns(0, 1, 2)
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
            if (!line.isEmpty()) {
                rows.add(Arrays.asList(line.split(",")));
            }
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

    private static Sheet selectColumns(Sheet sheet, int... indices) {
        List<Integer> validIndices = filterValidIndices(sheet, indices);
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int index : validIndices) {
                newRow.add(row.get(index));
            }
            selectedRows.add(newRow);
        }
        return new Sheet(selectedRows);
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (row.get(col).equals(value)) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (!row.get(col).isEmpty()) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.rows);
        Collections.sort(sortedRows, Comparator.comparing(row -> row.get(col)));
        return new Sheet(sortedRows);
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.rows) {
            try {
                sum += Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }

    private static List<Integer> filterValidIndices(Sheet sheet, int... indices) {
        List<Integer> validIndices = new ArrayList<>();
        for (int index : indices) {
            if (index >= 0 && index < sheet.headerSize()) {
                validIndices.add(index);
            }
        }
        return validIndices;
    }

    public static class Pipeline {
        private Sheet sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private int[] selectIndices;
        private int[] filterEqualColumns;
        private String[] filterEqualValues;
        private int[] filterNonEmptyColumns;
        private int[] sortColumns;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
            this.selectIndices = new int[0];
            this.filterEqualColumns = new int[0];
            this.filterEqualValues = new String[0];
            this.filterNonEmptyColumns = new int[0];
            this.sortColumns = new int[0];
        }

        public Pipeline selectColumns(int... indices) {
            this.selectIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterEqualColumns = addElement(this.filterEqualColumns, columnIndex);
            this.filterEqualValues = addElement(this.filterEqualValues, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filterNonEmptyColumns = addElement(this.filterNonEmptyColumns, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColumns = addElement(this.sortColumns, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            this.sumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            sheet = applySelection(sheet, selectIndices);
            sheet = applyFilters(sheet, filterEqualColumns, filterEqualValues);
            sheet = applyNonEmptyFilters(sheet, filterNonEmptyColumns);
            sheet = applySorts(sheet, sortColumns);
            double aggregateSum = sumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            return new PipelineResult(aggregateSum, sheet);
        }

        private Sheet applySelection(Sheet sheet, int... indices) {
            return selectColumns(sheet, indices);
        }

        private Sheet applyFilters(Sheet sheet, int[] cols, String[] values) {
            for (int i = 0; i < cols.length; i++) {
                sheet = filterEquals(sheet, cols[i], values[i]);
            }
            return sheet;
        }

        private Sheet applyNonEmptyFilters(Sheet sheet, int[] cols) {
            for (int col : cols) {
                sheet = filterNonEmpty(sheet, col);
            }
            return sheet;
        }

        private Sheet applySorts(Sheet sheet, int[] cols) {
            for (int col : cols) {
                sheet = sortBy(sheet, col);
            }
            return sheet;
        }

        private static <T> T[] addElement(T[] array, T newElement) {
            List<T> list = new ArrayList<>(Arrays.asList(array));
            list.add(newElement);
            return list.toArray((T[]) java.lang.reflect.Array.newInstance(array.getClass().getComponentType(), list.size()));
        }
    }

    public static class PipelineResult {
        private final double aggregateSum;
        private final int filteredCount;
        private final Sheet sheet;

        public PipelineResult(double aggregateSum, Sheet sheet) {
            this.aggregateSum = aggregateSum;
            this.filteredCount = sheet.rows.size();
            this.sheet = sheet;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(sheet);
        }
    }

    private static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public int headerSize() {
            return rows.isEmpty() ? 0 : rows.get(0).size();
        }
    }
}