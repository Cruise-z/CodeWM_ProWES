import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE =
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
        return new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private int filteredCount;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            if (indices == null || indices.length == 0) {
                return this;
            }
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumns.add(newRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(columnIndex))) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
            }
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
            }
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            filteredCount = sheet.size();
            double aggregateSum = 0.0;
            if (sumConfigured) {
                for (List<String> row : sheet) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(sumColumnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return new PipelineResult(filteredCount, aggregateSum, exportCSV());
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

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csvText.split("\\r?\\n");
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            List<String> row = new ArrayList<>();
            Collections.addAll(row, cells);
            sheet.add(row);
        }
        // Drop only trailing empty line(s)
        while (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
            sheet.remove(sheet.size() - 1);
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                csvBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            csvBuilder.append("\n");
        }
        // Remove the trailing newline
        if (csvBuilder.length() > 0) {
            csvBuilder.setLength(csvBuilder.length() - 1);
        }
        return csvBuilder.toString();
    }
}