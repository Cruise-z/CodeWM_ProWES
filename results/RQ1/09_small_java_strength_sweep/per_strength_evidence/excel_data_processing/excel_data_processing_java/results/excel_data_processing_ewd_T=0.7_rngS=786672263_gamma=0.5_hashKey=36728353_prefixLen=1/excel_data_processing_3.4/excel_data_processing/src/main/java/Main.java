import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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
        return new Pipeline(demoCsvFixture)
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
        List<List<String>> rows = Arrays.stream(lines)
                .map(line -> Arrays.asList(line.split(",", -1)))
                .collect(Collectors.toList());
        if (!rows.get(rows.size() - 1).stream().allMatch(cell -> cell.isEmpty())) {
            throw new IllegalStateException("Trailing line should be empty if present.");
        }
        return new Sheet(rows.subList(0, rows.size() - 1));
    }

    private String exportCSV(Sheet sheet) {
        return sheet.getRows().stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
    }

    private Sheet selectColumns(Sheet sheet, int[] indices) {
        List<List<String>> filteredRows = sheet.getRows().stream()
                .map(row -> {
                    List<String> newRow = new ArrayList<>();
                    for (int index : indices) {
                        if (index < row.size()) {
                            newRow.add(row.get(index));
                        } else {
                            newRow.add("");
                        }
                    }
                    return newRow;
                })
                .collect(Collectors.toList());
        return new Sheet(filteredRows);
    }

    private Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = sheet.getRows().stream()
                .filter(row -> col < row.size() && value.equals(getCellSafe(row, col)))
                .collect(Collectors.toList());
        return new Sheet(filteredRows);
    }

    private Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = sheet.getRows().stream()
                .filter(row -> col < row.size() && !getCellSafe(row, col).isEmpty())
                .collect(Collectors.toList());
        return new Sheet(filteredRows);
    }

    private Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.getRows());
        sortedRows.sort(Comparator.comparing((List<String> row) -> getCellSafe(row, col)));
        return new Sheet(sortedRows);
    }

    private double sumColumn(Sheet sheet, int col) {
        return sheet.getRows().stream()
                .mapToDouble(row -> {
                    try {
                        return Double.parseDouble(getCellSafe(row, col));
                    } catch (NumberFormatException e) {
                        return 0.0;
                    }
                })
                .sum();
    }

    private String getCellSafe(List<String> row, int index) {
        return index < row.size() ? row.get(index) : "";
    }

    private class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = new ArrayList<>(rows);
        }

        public List<List<String>> getRows() {
            return Collections.unmodifiableList(this.rows);
        }
    }

    public class Pipeline {
        private Sheet sheet;
        private Integer aggregateCol = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.sheet = Main.this.selectColumns(this.sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = Main.this.filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = Main.this.filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = Main.this.sortBy(this.sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double sum = aggregateCol == null ? 0.0 : Main.this.sumColumn(this.sheet, aggregateCol);
            String exportCsv = exportCSV(this.sheet);
            return new PipelineResult(this.sheet, sum, exportCsv);
        }
    }

    public class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(Sheet sheet, double sum, String exportCSV) {
            this.filteredCount = sheet.getRows().size();
            this.aggregateSum = sum;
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