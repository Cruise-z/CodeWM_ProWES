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
        private final List<List<String>> rows;
        private final boolean[] selectedColumns;
        private Integer sumColumnIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.selectedColumns = new boolean[rows.get(0).size()];
            Arrays.fill(this.selectedColumns, true);
        }

        public Pipeline selectColumns(int... indices) {
            Arrays.fill(selectedColumns, false);
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            retainRowsWhere(row -> value.equals(getSelectedCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            retainRowsWhere(row -> !"".equals(getSelectedCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> getSelectedCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            selectColumnsInRows();
            int filteredCount = rows.size();
            double aggregateSum = sumColumnIndex != null ? sumColumn() : 0.0;
            String csvExport = exportCSV();
            return new PipelineResult(filteredCount, aggregateSum, csvExport);
        }

        private void retainRowsWhere(java.util.function.Predicate<List<String>> condition) {
            for (int i = rows.size() - 1; i > 0; i--) { // skip header
                if (!condition.test(rows.get(i))) {
                    rows.remove(i);
                }
            }
        }

        private void selectColumnsInRows() {
            for (int i = 0; i < rows.size(); i++) {
                rows.set(i, filterColumns(rows.get(i)));
            }
        }

        private List<String> filterColumns(List<String> row) {
            List<String> selected = new ArrayList<>();
            for (int i = 0; i < row.size(); i++) {
                if (selectedColumns[i]) {
                    selected.add(row.get(i));
                }
            }
            return selected;
        }

        private String getSelectedCellValue(List<String> row, int columnIndex) {
            return selectedColumns[columnIndex] ? row.get(Arrays.asList(selectedColumns).indexOf(true)) : "";
        }

        private double sumColumn() {
            double sum = 0.0;
            for (int i = 1; i < rows.size(); i++) { // skip header
                try {
                    String cellValue = getSelectedCellValue(rows.get(i), Arrays.asList(selectedColumns).indexOf(sumColumnIndex));
                    sum += Double.parseDouble(cellValue);
                } catch (NumberFormatException ignored) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                if (i > 0) {
                    sb.append('\n');
                }
                for (int j = 0; j < rows.get(i).size(); j++) {
                    if (j > 0) {
                        sb.append(',');
                    }
                    sb.append(rows.get(i).get(j));
                }
            }
            return sb.toString();
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvExport;

        public PipelineResult(int filteredCount, double aggregateSum, String csvExport) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvExport = csvExport;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csvText.split("\r?\n");
        for (String line : lines) {
            rows.add(new ArrayList<>(Arrays.asList(line.split(",", -1))));
        }
        if (!lines[lines.length - 1].isEmpty()) {
            // Ensure no extra empty line at the end
            rows.remove(rows.size() - 1);
        }
        return rows;
    }
}