import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsv = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsv)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCsv = exportCsv;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCsv;
        }
    }

    static class Pipeline {
        private List<List<String>> rows;
        private int[] selectIndices;
        private int aggregateCol = -1;

        Pipeline(String csvText) {
            rows = parseCSV(csvText);
            selectIndices = null;
            aggregateCol = -1;
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (int i = 0; i < lines.length; i++) {
                if (i == lines.length - 1 && lines[i].isEmpty()) continue;
                String[] cells = lines[i].split(",", -1);
                List<String> row = Arrays.asList(cells);
                sheet.add(row);
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < sheet.size(); r++) {
                List<String> row = sheet.get(r);
                for (int c = 0; c < row.size(); c++) {
                    if (c > 0) {
                        sb.append(',');
                    }
                    sb.append(row.get(c));
                }
                if (r < sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private Pipeline selectColumns(int... indices) {
            this.selectIndices = indices;
            return this;
        }

        private Pipeline filterEquals(int columnIndex, String value) {
            rows = filterRows(rows, (row, col) -> value.equals(row.get(col)));
            return this;
        }

        private Pipeline filterNonEmpty(int columnIndex) {
            rows = filterRows(rows, (row, col) -> !row.get(col).isEmpty());
            return this;
        }

        private Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        private Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        private PipelineResult run() {
            List<List<String>> selectedRows = applySelection(rows);
            int filteredCount = selectedRows.size();
            double aggregateSum = applyAggregation(selectedRows);
            String exportCsv = exportCSV(selectedRows);
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private List<List<String>> applySelection(List<List<String>> rows) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (selectIndices == null) {
                    selectedRows.add(row);
                } else {
                    List<String> newRow = new ArrayList<>();
                    for (int idx : selectIndices) {
                        newRow.add(row.get(idx));
                    }
                    selectedRows.add(newRow);
                }
            }
            return selectedRows;
        }

        private double applyAggregation(List<List<String>> rows) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    sum += Double.parseDouble(row.get(aggregateCol));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private interface RowPredicate {
            boolean test(List<String> row, int index);
        }

        private List<List<String>> filterRows(List<List<String>> rows, RowPredicate predicate) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : rows) {
                if (predicate.test(row, aggregateCol)) {
                    result.add(row);
                }
            }
            return result;
        }
    }
}