
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    public static void main(String[] args) {
        // Runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static class Pipeline {
        private List<List<String>> sheet;
        private boolean[] columnsSelected = new boolean[0];
        private List<Integer> selectedColumns = new ArrayList<>();
        private List<Integer> filtersEqualsColumn = new ArrayList<>();
        private List<String> filtersEqualsValue = new ArrayList<>();
        private List<Integer> filtersNonEmptyColumn = new ArrayList<>();
        private Integer sortByColumn = null;
        private Integer aggregateSumColumn = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            columnsSelected = new boolean[getMaxIndex(indices) + 1];
            for (int index : indices) {
                if (index >= 0 && index < sheet.get(0).size()) {
                    columnsSelected[index] = true;
                    selectedColumns.add(index);
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filtersEqualsColumn.add(columnIndex);
            filtersEqualsValue.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filtersNonEmptyColumn.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortByColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateSumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            applySelection();
            applyFilters();
            applySort();
            double aggregateSum = computeAggregateSum();
            int filteredCount = sheet.size();
            String exportCsv = exportCSV();
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private void applySelection() {
            if (!selectedColumns.isEmpty()) {
                sheet = selectColumns(sheet, selectedColumns.stream().mapToInt(i -> i).toArray());
            }
        }

        private void applyFilters() {
            for (int i = 0; i < filtersEqualsColumn.size(); i++) {
                sheet = filterEquals(sheet, filtersEqualsColumn.get(i), filtersEqualsValue.get(i));
            }
            for (int columnIndex : filtersNonEmptyColumn) {
                sheet = filterNonEmpty(sheet, columnIndex);
            }
        }

        private void applySort() {
            if (sortByColumn != null) {
                sheet = sortBy(sheet, sortByColumn);
            }
        }

        private double computeAggregateSum() {
            if (aggregateSumColumn == null || sheet.isEmpty()) {
                return 0.0;
            }
            return sumColumn(sheet, aggregateSumColumn);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("(\r?\n)+");
            for (String line : lines) {
                result.add(Arrays.asList(line.split(",", -1)));
            }
            return result;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                sb.append(String.join(",", row));
                sb.append("\n");
            }
            return sb.toString().stripTrailing();
        }

        private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    newRow.add(index < row.size() ? row.get(index) : "");
                }
                result.add(newRow);
            }
            return result;
        }

        private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < row.size() && row.get(col).equals(value)) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < row.size() && !row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>(sheet);
            Collections.sort(result, Comparator.comparing(row -> col < row.size() ? row.get(col) : ""));
            return result;
        }

        private static double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (col < row.size() && !row.get(col).isEmpty()) {
                    try {
                        sum += Double.parseDouble(row.get(col));
                    } catch (NumberFormatException e) {
                        // Ignore non-numeric values
                    }
                }
            }
            return sum;
        }

        private static int getMaxIndex(int[] array) {
            int max = Integer.MIN_VALUE;
            for (int value : array) {
                if (value > max) {
                    max = value;
                }
            }
            return max;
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