import java.util.ArrayList;
import java.util.Arrays;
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

    private Sheet parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        List<List<String>> rows = new ArrayList<>();
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                rows.add(Arrays.asList(line.split(",")));
            }
        }
        return new Sheet(rows);
    }

    private String exportCSV(Sheet sheet) {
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

    private Sheet selectColumns(Sheet sheet, int... indices) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    newRow.add(row.get(index));
                }
            }
            filteredRows.add(newRow);
        }
        return new Sheet(filteredRows);
    }

    private Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (col >= 0 && col < row.size() && value.equals(row.get(col))) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (col >= 0 && col < row.size() && !row.get(col).isEmpty()) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.rows);
        Collections.sort(sortedRows, Comparator.comparing(row -> {
            if (col >= 0 && col < row.size()) {
                return row.get(col);
            } else {
                return "";
            }
        }));
        return new Sheet(sortedRows);
    }

    private double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.rows) {
            if (col >= 0 && col < row.size()) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return sum;
    }

    public static class Pipeline {
        private Sheet sheet;
        private boolean aggregateSumConfigured = false;
        private int aggregateSumColumn = -1;
        private List<Integer> selectedColumns = null;

        public Pipeline(String csvText) {
            this.sheet = new Main().parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = new Main().filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = new Main().filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = new Main().sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumConfigured = true;
            this.aggregateSumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedColumns != null) {
                this.sheet = new Main().selectColumns(sheet, selectedColumns.stream().mapToInt(i -> i).toArray());
            }
            double aggregateSum = aggregateSumConfigured ? new Main().sumColumn(sheet, aggregateSumColumn) : 0.0;
            String exportCSV = new Main().exportCSV(sheet);
            return new PipelineResult(sheet.rows.size(), aggregateSum, exportCSV);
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