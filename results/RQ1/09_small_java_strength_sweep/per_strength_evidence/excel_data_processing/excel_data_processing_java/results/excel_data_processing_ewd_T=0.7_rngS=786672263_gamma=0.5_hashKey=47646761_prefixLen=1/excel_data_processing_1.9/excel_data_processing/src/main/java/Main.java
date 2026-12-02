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
        private double aggregateSum;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> !value.equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> "".equals(getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    aggregateSum += Double.parseDouble(getCellValue(row, columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(this);
        }

        private String getCellValue(List<String> row, int columnIndex) {
            if (columnIndex >= 0 && columnIndex < row.size()) {
                return row.get(columnIndex);
            }
            return "";
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedSheet = new ArrayList<>();
            String[] lines = csvText.trim().split("\n");
            for (String line : lines) {
                parsedSheet.add(Arrays.asList(line.split(",", -1)));
            }
            // Drop only trailing empty line(s)
            if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }
            return parsedSheet;
        }

        private String exportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }

        private int getFilteredCount() {
            return sheet.size();
        }
    }

    public static class PipelineResult {
        private final Pipeline pipeline;

        public PipelineResult(Pipeline pipeline) {
            this.pipeline = pipeline;
        }

        public int getFilteredCount() {
            return pipeline.getFilteredCount();
        }

        public double getAggregateSum() {
            if (pipeline.sumConfigured) {
                return pipeline.aggregateSum;
            }
            return 0.0;
        }

        public String getExportCSV() {
            return pipeline.exportCSV();
        }
    }
}