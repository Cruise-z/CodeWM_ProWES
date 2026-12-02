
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

    public static PipelineResult demoPipeline() {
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
        private List<List<String>> sheet;
        private int? sumColumn = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedColumns.add(selectedRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(getCellValue(row, columnIndex))) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> nonEmptyRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!getCellValue(row, columnIndex).equals("")) {
                    nonEmptyRows.add(row);
                }
            }
            this.sheet = nonEmptyRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregationSum = this.sumColumn != null ? sumColumn(sumColumn) : 0.0;
            return new PipelineResult(sheet, aggregationSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] rows = csvText.split("\\r?\\n");
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String row : rows) {
                // handle empty lines dropped safely
                if (row.trim().isEmpty()) {
                    continue;
                }
                // handle empty cells between commas
                parsedSheet.add(Arrays.asList(row.split(",", -1)));
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            // removes trailing newline
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }

        private String getCellValue(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(getCellValue(row, columnIndex));
                } catch (NumberFormatException e) {
                    // ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregationSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> rows, double aggregationSum) {
            this.rows = rows;
            this.filteredCount = rows.size();
            this.aggregationSum = aggregationSum;
            this.exportCSV = new Pipeline("").exportCSV(rows);
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregationSum;
        }

        public String getExportCSV() {
            return exportCSV;
        }
    }
}