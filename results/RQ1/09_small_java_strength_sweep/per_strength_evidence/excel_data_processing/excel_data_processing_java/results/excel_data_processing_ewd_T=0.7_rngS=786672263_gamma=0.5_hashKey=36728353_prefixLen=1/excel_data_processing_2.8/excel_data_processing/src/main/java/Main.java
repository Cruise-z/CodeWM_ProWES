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
        Collections.sort(sortedRows, Comparator.comparing(row -> col < row.size() ? row.get(col) : ""));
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
                }).sum();
    }

    public static class Pipeline {
        private Sheet sheet;
        private List<Integer> selectedIndices;
        private List<Predicate> filters;
        private Integer sortCol;
        private Integer aggregateCol;

        public Pipeline(String csvText) {
            this.sheet = new Main().parseCSV(csvText);
            this.selectedIndices = null;
            this.filters = new ArrayList<>();
            this.sortCol = null;
            this.aggregateCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.stream(indices).boxed().collect(Collectors.toList());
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
            this.sortCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                this.sheet = new Main().selectColumns(this.sheet, selectedIndices.stream().mapToInt(i -> i).toArray());
            }
            for (Predicate filter : filters) {
                this.sheet = filter.apply(this.sheet);
            }
            if (sortCol != null) {
                this.sheet = new Main().sortBy(this.sheet, sortCol);
            }
            double sum = aggregateCol != null ? new Main().sumColumn(this.sheet, aggregateCol) : 0.0;
            String export = new Main().exportCSV(this.sheet);
            return new PipelineResult(this.sheet.rows.size(), sum, export);
        }
    }

    private interface Predicate {
        Sheet apply(Sheet sheet);
    }

    private class ColumnFilter implements Predicate {
        private final int columnIndex;
        private final String value;

        public ColumnFilter(int columnIndex, String value) {
            this.columnIndex = columnIndex;
            this.value = value;
        }

        @Override
        public Sheet apply(Sheet sheet) {
            List<List<String>> filteredRows = sheet.rows.stream()
                    .filter(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)))
                    .collect(Collectors.toList());
            return new Sheet(filteredRows);
        }
    }

    private class NonEmptyFilter implements Predicate {
        private final int columnIndex;

        public NonEmptyFilter(int columnIndex) {
            this.columnIndex = columnIndex;
        }

        @Override
        public Sheet apply(Sheet sheet) {
            List<List<String>> filteredRows = sheet.rows.stream()
                    .filter(row -> columnIndex < row.size() && !"".equals(row.get(columnIndex)))
                    .collect(Collectors.toList());
            return new Sheet(filteredRows);
        }
    }

    private class Sheet {
        List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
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