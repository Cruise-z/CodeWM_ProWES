
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Main {
    private static final String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    public static void main(String[] args) {
        // Run a deterministic in-memory demo pipeline and print nothing
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        return pipeline.selectColumns(0, 1, 2)
                      .filterEquals(0, "US")
                      .filterEquals(1, "Widget")
                      .filterNonEmpty(2)
                      .sortBy(2)
                      .aggregateSum(2)
                      .run();
    }

    private static class Pipeline {
        private List<List<String>> sheet = new ArrayList<>();
        private boolean[] columnsSelected = new boolean[0];
        private boolean sortConfigured = false;
        private boolean aggConfigured = false;
        private int aggregateCol = -1;

        Pipeline(String csvText) {
            String[] rows = csvText.replace("\r\n", "\n").split("\n");
            for (String row : rows) {
                sheet.add(Arrays.asList(row.split(",", -1)));
            }
            columnsSelected = new boolean[sheet.get(0).size()];
            Arrays.fill(columnsSelected, true);
        }

        Pipeline selectColumns(int... indices) {
            columnsSelected = new boolean[sheet.get(0).size()];
            for (int index : indices) {
                if (index >= 0 && index < columnsSelected.length) {
                    columnsSelected[index] = true;
                }
            }
            return this;
        }

        Pipeline filterEquals(int columnIndex, String value) {
            applyFilter(row -> getValue(row, columnIndex).equals(value));
            return this;
        }

        Pipeline filterNonEmpty(int columnIndex) {
            applyFilter(row -> !getValue(row, columnIndex).isEmpty());
            return this;
        }

        Pipeline sortBy(int columnIndex) {
            sortConfigured = true;
            Collections.sort(sheet, (a, b) ->
                             getValue(a, columnIndex).compareTo(getValue(b, columnIndex)));
            return this;
        }

        Pipeline aggregateSum(int columnIndex) {
            aggregateCol = columnIndex;
            aggConfigured = true;
            return this;
        }

        PipelineResult run() {
            selectColumns(columnsSelected);
            selectColumns(columnsSelected);

            PipelineResult result = new PipelineResult(sheet);
            if (aggConfigured) {
                result.aggSum = sumColumn(sheet, aggregateCol);
            }
            return result;
        }

        private void selectColumns(boolean[] columnsSelected) {
            for (int i = sheet.size() - 1; i >= 0; i--) {
                sheet.set(i, selectColumns(sheet.get(i), columnsSelected));
            }
        }

        private static List<String> selectColumns(List<String> row, boolean[] columnsSelected) {
            List<String> selectedColumnsRow = new ArrayList<>();
            for (int i = 0; i < row.size(); ++i) {
                if (columnsSelected[i]) {
                    selectedColumnsRow.add(row.get(i));
                }
            }
            return selectedColumnsRow;
        }

        private static String getValue(List<String> row, int idx) {
            try {
                return idx >= 0 && idx < row.size() ? row.get(idx) : "";
            } catch (IndexOutOfBoundsException ignore) {
                return "";
            }
        }

        private static double toDoubleOrNull(String s) {
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }

        private static void applyFilter(List<List<String>> sheet, java.util.function.Predicate<List<String>> predicate) {
            for (int i = sheet.size() - 1; i > 0; i--) { // Skip header
                if (!predicate.test(sheet.get(i))) {
                    sheet.remove(i);
                }
            }
        }

        private static void applyFilter(java.util.function.Predicate<List<String>> predicate) {
            applyFilter(sheet, predicate);
        }

        private static double sumColumn(List<List<String>> sheet, int idx) {
            double sum = 0.0;
            for (int i = 1; i < sheet.size(); ++i) { // Skip header
                sum += toDoubleOrNull(sheet.get(i).get(idx));
            }
            return sum;
        }
    }

    private static class PipelineResult {
        private final int filteredCount;
        private final double aggSum;
        private final String export;

        PipelineResult(List<List<String>> result) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : result) {
                joinCellsInto(sb, row);
                sb.append('\n');
            }
            sb.setLength(sb.length() - '\n');
            this.export = sb.toString();
            this.filteredCount = result.size() - 1; // -1 to exclude header
            this.aggSum = 0; // This needs initialization
        }

        PipelineResult(List<List<String>> result, double aggregateSum) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : result) {
                joinCellsInto(sb, row);
                sb.append('\n');
            }
            sb.setLength(sb.length() - '\n');
            this.export = sb.toString();
            this.filteredCount = result.size() - 1; // -1 to exclude header
            this.aggSum = aggregateSum;
        }


        static private void joinCellsInto(StringBuilder builder, List<String> cells){
            for (int i = 0; i <cells.size() ; i++){
                builder.append(cells.get(i));

                // If we are not the last element, add ","
                if (i != (cells.size() -1)){
                    builder.append(",");
                }

            }
        }


        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return this.aggSum;
        }

        public String getExportCSV() {
            return export;
        }
    }
}