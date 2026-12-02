import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public static Main.PipelineResult demoPipeline() {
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

        private final List<List<String>> sheet;
        private final boolean[] selectedColumns;
        private final List<Integer> filterEqualsColumns = new ArrayList<>();
        private final String filterEqualsValue = "";
        private final List<Integer> filterNonEmptyColumns = new ArrayList<>();
        private Integer sortByColumn = null;
        private Integer sumColumn = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            for (int i = 0; i < this.sheet.get(0).size(); ++i) {
                this.selectedColumns[i] = true;
            }
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < this.sheet.get(0).size(); ++i) {
                this.selectedColumns[i] = false;
            }
            for (int idx : indices) {
                if (idx >= 0 && idx < this.sheet.get(0).size()) {
                    this.selectedColumns[idx] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterEqualsColumns.add(columnIndex);
            this.filterEqualsValue = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filterNonEmptyColumns.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // Apply column selection
            if (!isIdentitySelection(this.selectedColumns)) {
                this.sheet.forEach(this::applySelection);
            }

            // Apply filtering
            Iterator<List<String>> rowIterator = this.sheet.iterator();
            while (rowIterator.hasNext()) {
                final List<String> currentRow = rowIterator.next();

                for (final int columnIndex : this.filterEqualsColumns) {
                    if (!currentRow.size() > columnIndex || !this.filterEqualsValue.equals(currentRow.get(columnIndex))) {
                        rowIterator.remove();
                        break;
                    }
                }

                for (final int columnIndex : this.filterNonEmptyColumns) {
                    if (!(currentRow.size() > columnIndex && !currentRow.get(columnIndex).isEmpty())) {
                        rowIterator.remove();
                        break;
                    }
                }
            }

            // Apply sort
            if (this.sortByColumn != null) {
                final Comparator<List<String>> rowComparator = rowComparatorByColumnIndex();
                this.sheet.sort(rowComparator);
            }

            // Calculate aggregation (sum)
            double sum = 0.0;
            if (this.sumColumn != null) {
                for (final List<String> currentRow : this.sheet) {
                    try {
                        if (currentRow.size() > this.sumColumn) {
                            final String value = currentRow.get(sumColumn);
                            final double parsed = Double.parseDouble(value);
                            sum += parsed;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }

            // Create and return result
            return new PipelineResult(this.filteredRowCount(), this.sheet, this.sheetToExportCSV(), sum);

        }

        private boolean isIdentitySelection(boolean[] selection) {
            for (boolean b : selection) {
                if (!b) {
                    return false;
                }
            }
            return true;
        }

        private void applySelection(List<String> currentRow) {
            final Iterator<String> colIterator = currentRow.iterator();
            int colIndex = 0;
            while (colIterator.hasNext()) {
                colIterator.next();
                if (!selectedColumns[colIndex++]) {
                    colIterator.remove();
                }
            }
        }

        private Comparator<List<String>> rowComparatorByColumnIndex() {
            return new RowComparatorByColumnIndex();
        }

        private int filteredRowCount() {
            return sheet.isEmpty() ? 0 : sheet.size();
        }

        private String sheetToExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.sheet.size(); ++i) {
                final String line = String.join(",", this.sheet.get(i));
                sb.append(line);
                if (i < this.sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private class RowComparatorByColumnIndex implements Comparator<List<String>> {
            @Override
            public int compare(List<String> r1, List<String> r2) {
                if (sortByColumn == null) {
                    return 0;
                }
                if (sortByColumn < 0 || sortByColumn >= Math.max(r1.size(), r2.size())) {
                    throw new IndexOutOfBoundsException(
                            String.format("Invalid sort column index: %d", sortByColumn));
                }
                return r1.get(sortByColumn).compareTo(r2.get(sortByColumn));
            }
        }
    }

    public static class PipelineResult {

        private final int filteredRowCount;
        private final double aggregateSum;
        private final String csvExport;

        public PipelineResult(final int rowCount, final List<List<String>> sheet, final String csvExport, final double aggregateSum) {
            this.filteredRowCount = rowCount;
            this.aggregateSum = aggregateSum;
            this.csvExport = csvExport;
        }

        public int getFilteredCount() {
            return filteredRowCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }

    private static Sheet parseCSV(String csv) {
        try (BufferedReader br = new BufferedReader(new StringReader(csv));
             var lines = br.lines();
        ) {
            Map<String, List<String>> sheet = new LinkedHashMap<>(); // LinkedHashMap to preserve order
            List<String> currentRow = new ArrayList<>();
            for (String rawLine : (Iterable<String>) () -> lines.filter(s -> !s.isEmpty()).iterator()) {
                String line = rawLine;
                if (line.contains(System.lineSeparator())) {
                    line = line.trim().split("\r|\n")[0];
                }
                String[] parts = line.split(",");
                for (String part : parts) {
                    String cell = part.trim();
                    currentRow.add(cell);
                }
                final String key = String.join(",", currentRow);
                if (!"".equalsIgnoreCase(key.trim()) && !sheet.containsKey(key.trim())) {
                    sheet.put(String.join(",", currentRow), new ArrayList<>(currentRow));
                }
                currentRow.clear();
            }
            return new Sheet(sheet.values().stream().toList());
        } catch (IOException e) {
            throw new IllegalStateException("Failed parsing the CSV text", e);
        }
    }

    private static String exportCSV(final Sheet s) {
        return String.join(System.lineSeparator(),
                          s.rows()
                           .stream()
                           .map(list -> String.join(",", list))
                           .toList());
    }

    private static Sheet filterEquals(final Sheet s, int col, final String value) {
        final String target = value == null ? "" : value;
        return new Sheet(filter(s, col, cell -> target.equalsIgnoreCase(cell)));
    }

    private static Sheet filterNonEmpty(Sheet s, int col) {
        return new Sheet(filter(s, col, cell -> !cell.isEmpty()));
    }

    private static Sheet sortBy(Sheet s, int col) {
        List<List<String>> rows = new ArrayList<>(s.rows());
        rows.sort(Comparator.comparing(row -> safeGetCellOrFallback(row, col)));
        return new Sheet(rows);
    }

    private static Sheet selectColumns(final Sheet s, final int[] indices) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (var row : s.rows()) {
            filteredRows.add(new ArrayList<>(row(row, indices).values()));
        }
        return new Sheet(filteredRows);
    }

    private static double sumColumn(final Sheet s, int col) {
        double sum = 0;
        for (var row : s.rows()) {
            if (row.size() > col) {
                try {
                    String value = row.get(col).trim();
                    if (!value.isEmpty()) {
                        double parsed = Double.parseDouble(value);
                        sum += parsed;
                    }
                } catch (NumberFormatException ignored) {
                    continue;
                }
            }
        }
        return sum;
    }

    private static boolean safeGetCellOrFallback(List<String> row, int col) {
        if (row.size() > col) {
            return String.CASE_INSENSITIVE_ORDER.compare(row.get(col), "").equals(0);
        }
        return false;
    }

    private static Sheet filter(final Sheet s, final int col, final Predicate predicate) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (var row : s.rows()) {
            if (row.size() > col && predicate.test((row.get(col)))) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows);
    }

    private static Row row(final Row row, final int... colIndices) {
        return new Row(Map.copyOf(indexValues(row, colIndices)));
    }

    private static Row row(final List<String> values, final int... colIndices) {
        return new Row(Map.copyOf(indexValues(values, colIndices)));
    }

    private static Map<String, String> indexValues(List<String> values, int... colIndices) {
        int maxIdx = colIndices[0];
        for (int idx : colIndices) {
            if (idx > maxIdx) {
                maxIdx = idx;
            }
        }
        Map<String, String> indexMap = new LinkedHashMap<>(Math.max(colIndices.length, maxIdx + 1));

        for (int idx : colIndices) {
            if (idx < values.size()) {
                indexMap.put(String.valueOf(idx), values.get(idx).trim());
            } else {
                indexMap.put(String.valueOf(idx), "");
            }
        }
        return Map.copyOf(indexMap);
    }

    interface Row {
        List<String> values();
        default String getValueAt(final int idx) {
            return values().size() > idx ? values().get(idx) : "";
        }
    }

    interface Sheet {
        List<List<String>> rows(); // Return a List<List<String>> where each list is the row
    }

    interface Predicate {
        boolean test(String cell);
    }
}