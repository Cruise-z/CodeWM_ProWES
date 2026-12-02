import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.DoublePredicate;

## src/main/java/Main.java
class Main {
    
    private final String demoCsvFixture = 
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
        return new Pipeline("region,product,qty,price\n" +
                           "US,Widget,3,9.99\n" +
                           "EU,Widget,2,8.50\n" +
                           "US,Gadget,,12.00\n" +
                           "US,Widget,foo,7.25\n" +
                           "APAC,Widget,5,8.00\n" +
                           "US,Widget,1," +
                          ")
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2)
            .run();
    }


    public static class Pipeline {
        private List<List<String>> sheet;
        private List<List<String>> filteredSheet;
        private Integer aggregateColIdx = null;
        private Double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.filteredSheet = new ArrayList<>(sheet);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : filteredSheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumns.add(newRow);
            }
            this.filteredSheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filteredSheet = filterRows(filteredSheet, columnIndex, s -> s.equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filteredSheet = filterRows(filteredSheet, columnIndex, s -> !s.isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(filteredSheet, Comparator.comparing(list -> 
                                                               (list.size() <= columnIndex) ? "" : list.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColIdx = columnIndex;
            this.aggregateSum = 0.0;

            for (List<String> row : filteredSheet) {
                if (row.size() <= columnIndex) continue;

                String cellValue = row.get(columnIndex).strip();

                if (!cellValue.matches("-?\\d+\\.?\\d*")) {
                    continue; // skip non-parseable numbers
                }

                aggregateSum += Double.parseDouble(cellValue);
            }

            return this;
        }

        public PipelineResult run() {
            if (this.sheet.isEmpty()) {
                throw new IllegalStateException("No rows in sheet to run pipeline on.");
            }

            List<List<String>> resultSheet = new ArrayList<>(filteredSheet);

            String exportCSVString = exportCSV(resultSheet);
            int filteredCount = filteredSheet.size();
            
            if (this.aggregateColIdx != null) {  // only calculate aggregate sum if specified column exists
                aggregateSum();
            } else {
                aggregateSum = 0.0;             // otherwise, sum is zero
            }

            return new PipelineResult(resultSheet.size(), aggregateSum, exportCSVString);
        }

        private List<List<String>> filterRows(List<List<String>> rows, int columnIndex, StringPredicate predicate) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : rows) {
                if (predicate.apply(getSafeCell(row, columnIndex))) {
                    result.add(row);
                }
            }
            return result;
        }

        private Double aggregateSum() {
            this.aggregateSum = 0.0;

            for (List<String> row : filteredSheet) {
                if (this.aggregateColIdx != null && this.aggregateColIdx < row.size()) {
                    try {
                        Double val = Double.parseDouble(row.get(this.aggregateColIdx));
                        this.aggregateSum += val;
                    } catch (NumberFormatException ignored) {}
                }
            }

            return this.aggregateSum;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    if (j != 0) sb.append(",");
                    sb.append(row.get(j));
                }
                if (i != sheet.size() - 1) sb.append("\n");
            }
            return sb.toString();
        }

        private Sheet parseCSV(String csv) {
            String[] lines = csv.split("\r?\n");
            List<List<String>> sheet = new ArrayList<>();

            for (String line : lines) {
                if (!line.trim().isEmpty() && !lines[lines.length - 1].equals(line)) {
                    sheet.add(Arrays.asList(line.split(",")));
                }
            }

            if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
                sheet.remove(sheet.size() - 1); // drop trailing empty line(s) safely
            }

            return sheet;
        }

        private interface StringPredicate {
            boolean apply(String str);
        }

        private String getSafeCell(List<String> row, int index) {
            if (index < 0 || row == null || row.size() <= index) return ""; // safe empty string
            else return row.get(index);                                      // actual cell value
        }
    }


    public static class PipelineResult {

        private final int filteredCount;
        private final Double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int count, double sum, String exportCSV) {
            this.filteredCount = count;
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


    private interface Sheet extends List<List<String>> {
        // marker interface for better readability
    }


}