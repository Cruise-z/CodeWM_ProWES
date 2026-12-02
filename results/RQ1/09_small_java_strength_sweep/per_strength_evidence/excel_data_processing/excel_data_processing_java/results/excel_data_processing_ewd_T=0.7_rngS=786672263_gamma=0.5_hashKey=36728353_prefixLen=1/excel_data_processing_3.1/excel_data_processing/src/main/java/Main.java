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
        if (!rows.get(rows.size() - 1).stream().allMatch(String::isEmpty)) {
            throw new IllegalArgumentException("Trailing line should be empty if present");
        }
        if (!rows.isEmpty() && rows.get(rows.size() - 1).stream().allMatch(String::isEmpty)) {
            rows.remove(rows.size() - 1);
        }
        return new Sheet(rows);
    }

    private String exportCSV(Sheet sheet) {
        return sheet.rows.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
    }

    private Sheet selectColumns(Sheet sheet, int[] indices) {
        List<List<String>> filteredRows = sheet.rows.stream()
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
        List<List<String>> filteredRows = sheet.rows.stream()
                .filter(row -> col < row.size() && value.equals(row.get(col)))
                .collect(Collectors.toList());
        return new Sheet(filteredRows);
    }

    private Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = sheet.rows.stream()
                .filter(row -> col < row.size() && !"".equals(row.get(col)))
                .collect(Collectors.toList());
        return new Sheet(filteredRows);
    }

    private Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.rows);
        Collections.sort(sortedRows, Comparator.comparing((List<String> row) -> col < row.size() ? row.get(col) : ""));
        return new Sheet(sortedRows);
    }

    private double sumColumn(Sheet sheet, int col) {
        return sheet.rows.stream()
                .mapToDouble(row -> {
                    try {
                        return col < row.size() && !"".equals(row.get(col)) ? Double.parseDouble(row.get(col)) : 0.0;
                    } catch (NumberFormatException e) {
                        return 0.0;
                    }
                })
                .sum();
    }

    public static class Pipeline {

        private Sheet sheet;
        private List<Integer> selectedColumns = null;
        private List<Predicate<List<String>>> filters = new ArrayList<>();
        private Integer sortColumn = null;
        private Integer aggregateColumn = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = Arrays.stream(indices).boxed().collect(Collectors.toList());
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> columnIndex < row.size() && !"".equals(row.get(columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            Sheet currentSheet = sheet;
            if (selectedColumns != null) {
                currentSheet = selectColumns(currentSheet, selectedColumns.stream().mapToInt(i -> i).toArray());
            }
            for (Predicate<List<String>> filter : filters) {
                currentSheet = filter(currentSheet, filter);
            }
            if (sortColumn != null) {
                currentSheet = sortBy(currentSheet, sortColumn);
            }
            double sum = aggregateColumn != null ? sumColumn(currentSheet, aggregateColumn) : 0.0;
            String export = exportCSV(currentSheet);
            return new PipelineResult(currentSheet.rows.size(), sum, export);
        }

        private Sheet filter(Sheet sheet, Predicate<List<String>> filter) {
            List<List<String>> filteredRows = sheet.rows.stream()
                    .filter(filter)
                    .collect(Collectors.toList());
            return new Sheet(filteredRows);
        }
    }

    private interface Predicate<T> {
        boolean test(T t);
    }

    private static class Sheet {
        List<List<String>> rows;

        Sheet(List<List<String>> rows) {
            this.rows = rows;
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
}