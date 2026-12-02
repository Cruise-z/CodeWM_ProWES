import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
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
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            if (!line.isEmpty()) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                csvBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            csvBuilder.append("\n");
        }
        // Remove the trailing newline
        return csvBuilder.length() > 0 ? csvBuilder.substring(0, csvBuilder.length() - 1) : "";
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
        List<List<String>> newSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    newRow.add(row.get(index));
                } else {
                    newRow.add("");
                }
            }
            newSheet.add(newRow);
        }
        return newSheet;
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (value.equals(getCellValue(row, col))) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (!getCellValue(row, col).isEmpty()) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        List<List<String>> sortedSheet = new ArrayList<>(sheet);
        Collections.sort(sortedSheet, Comparator.comparing(row -> getCellValue(row, col)));
        return sortedSheet;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                String cellValue = getCellValue(row, col);
                if (!cellValue.isEmpty()) {
                    sum += Double.parseDouble(cellValue);
                }
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }

    private static String getCellValue(List<String> row, int col) {
        return col >= 0 && col < row.size() ? row.get(col) : "";
    }

    public static class Pipeline {

        private List<List<String>> sheet;
        private boolean[] selectedColumns;
        private List<Integer> selectedIndices;
        private int? sumColumnIndex = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices = Arrays.stream(indices).boxed().toList();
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
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                sheet = selectColumns(sheet, selectedIndices.stream().mapToInt(i -> i).toArray());
            }
            int filteredCount = sheet.size();
            double aggregateSum = sumColumnIndex != null ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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