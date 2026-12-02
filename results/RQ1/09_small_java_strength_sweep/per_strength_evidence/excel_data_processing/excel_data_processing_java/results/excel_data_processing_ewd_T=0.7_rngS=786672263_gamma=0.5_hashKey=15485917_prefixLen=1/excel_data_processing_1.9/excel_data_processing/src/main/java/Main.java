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
        private int[] selectedIndices;
        private int filterColumnIndex = -1;
        private String filterValue;
        private boolean filterNonEmptyFlag;
        private int sortColumnIndex = -1;
        private int sumColumnIndex = -1;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterColumnIndex = columnIndex;
            this.filterValue = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filterNonEmptyFlag = true;
            this.filterColumnIndex = columnIndex;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColumnIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                sheet = selectColumns(sheet, selectedIndices);
            }
            if (filterColumnIndex != -1) {
                sheet = filterEquals(sheet, filterColumnIndex, filterValue, filterNonEmptyFlag);
            }
            if (sortColumnIndex != -1) {
                sheet = sortBy(sheet, sortColumnIndex);
            }
            if (sumColumnIndex != -1) {
                aggregateSum = sumColumn(sheet, sumColumnIndex);
            }
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(sheet.size(), aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("(?<!\\r)\\n");
            List<List<String>> sheet = new ArrayList<>();
            for (String line : lines) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
            if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
                sheet.remove(sheet.size() - 1);
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row)).append('\n');
            }
            if (csv.length() > 0) {
                csv.setLength(csv.length() - 1);
            }
            return csv.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    }
                }
                selectedSheet.add(selectedRow);
            }
            return selectedSheet;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value, boolean nonEmptyFlag) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size()) {
                    String cellValue = row.get(columnIndex);
                    if ((nonEmptyFlag && !cellValue.isEmpty()) || (!nonEmptyFlag && cellValue.equals(value))) {
                        filteredSheet.add(row);
                    }
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> {
                if (columnIndex >= 0 && columnIndex < row.size()) {
                    return row.get(columnIndex);
                }
                return "";
            }));
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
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