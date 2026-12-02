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
        List<Integer> validIndices = Arrays.stream(indices)
            .boxed()
            .filter(idx -> idx >= 0 && idx < sheet.rows.get(0).size())
            .toList();
        
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int idx : validIndices) {
                newRow.add(row.get(idx));
            }
            selectedRows.add(newRow);
        }
        return new Sheet(selectedRows);
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (value.equals(row.get(col))) {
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
                // Ignore non-numeric values
            }
        }
        return sum;
    }

    public static class Pipeline {
        private Sheet sheet;
        private int[] selectColumnsIndices = {};
        private int[] filterEqualColumns = {};
        private String[] filterEqualValues = {};
        private int[] filterNonEmptyColumns = {};
        private int sortByColumn = -1;
        private int aggregateSumColumn = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectColumnsIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            int newSize = filterEqualColumns.length + 1;
            this.filterEqualColumns = Arrays.copyOf(filterEqualColumns, newSize);
            this.filterEqualColumns[newSize - 1] = columnIndex;
            this.filterEqualValues = Arrays.copyOf(filterEqualValues, newSize);
            this.filterEqualValues[newSize - 1] = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            int newSize = filterNonEmptyColumns.length + 1;
            this.filterNonEmptyColumns = Arrays.copyOf(filterNonEmptyColumns, newSize);
            this.filterNonEmptyColumns[newSize - 1] = columnIndex;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            Sheet current = this.sheet;

            if (selectColumnsIndices.length > 0) {
                current = selectColumns(current, selectColumnsIndices);
            }

            for (int i = 0; i < filterEqualColumns.length; i++) {
                current = filterEquals(current, filterEqualColumns[i], filterEqualValues[i]);
            }

            for (int col : filterNonEmptyColumns) {
                current = filterNonEmpty(current, col);
            }

            if (sortByColumn != -1) {
                current = sortBy(current, sortByColumn);
            }

            double aggregatedSum = (aggregateSumColumn != -1) ? sumColumn(current, aggregateSumColumn) : 0.0;

            return new PipelineResult(current.rows.size(), aggregatedSum, exportCSV(current));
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

    private static class Sheet {
        List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }
    }
}