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
            retainRowsWhere(row -> value.equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            retainRowsWhere(row -> !"".equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            selectAndSort();
            int filteredCount = rows.size();
            double aggregateSum = sumColumnIndex != null ? sumColumn(sumColumnIndex) : 0.0;
            String csvSnapshot = exportCSV();
            return new PipelineResult(filteredCount, aggregateSum, csvSnapshot);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> data = new ArrayList<>();
            String[] lines = csvText.trim().split("\r?\n");
            for (String line : lines) {
                data.add(new ArrayList<>(Arrays.asList(line.split(","))));
            }
            return data;
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                for (int j = 0; j < rows.get(i).size(); j++) {
                    if (j > 0) {
                        sb.append(',');
                    }
                    sb.append(rows.get(i).get(j));
                }
                if (i < rows.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private void retainRowsWhere(java.util.function.Predicate<List<String>> predicate) {
            for (int i = rows.size() - 1; i >= 0; i--) {
                if (!predicate.test(rows.get(i))) {
                    rows.remove(i);
                }
            }
        }

        private String getCellValue(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private void selectAndSort() {
            if (sumColumnIndex != null && !selectedColumns[sumColumnIndex]) {
                throw new IndexOutOfBoundsException("Selected column for sum is not included in the output.");
            }

            for (int i = rows.size() - 1; i >= 0; i--) {
                List<String> newRow = new ArrayList<>();
                for (int j = 0; j < rows.get(i).size(); j++) {
                    if (selectedColumns[j]) {
                        newRow.add(rows.get(i).get(j));
                    }
                }
                rows.set(i, newRow);
            }
            if (sumColumnIndex != null) {
                for (int i = 0; i < rows.get(0).size(); i++) {
                    if (selectedColumns[i]) {
                        sumColumnIndex = i;
                        break;
                    }
                }
            }
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    sum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvSnapshot;

        public PipelineResult(int filteredCount, double aggregateSum, String csvSnapshot) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvSnapshot = csvSnapshot;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvSnapshot;
        }
    }
}