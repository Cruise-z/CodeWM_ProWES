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
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            sumConfigured = false;
            sumColumnIndex = -1;
        }

        public Pipeline selectColumns(int... indices) {
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = sumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("(?<!\\r)\\n");
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : lines) {
                parsedSheet.add(Arrays.asList(line.split(",", -1)));
            }
            if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            return selectedSheet;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(getCellValue(row, col))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!getCellValue(row, col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Collections.sort(sheet, Comparator.comparing(row -> getCellValue(row, col)));
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(getCellValue(row, col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private String getCellValue(List<String> row, int col) {
            return col >= 0 && col < row.size() ? row.get(col) : "";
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