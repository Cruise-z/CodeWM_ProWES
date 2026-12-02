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
        // Run the demo pipeline
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private final List<List<String>> sheet;
        private List<Integer> selectedColumns = null;
        private double aggregateSum = 0.0;
        private int aggregateColumnIndex = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            if (selectedColumns == null) {
                selectedColumns = new ArrayList<>();
            }
            for (int index : indices) {
                selectedColumns.add(index);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> !getValueOrDefault(row, columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> getValueOrDefault(row, columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> getValueOrDefault(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedColumns != null) {
                applyColumnSelection(selectedColumns);
            }
            if (aggregateColumnIndex != -1) {
                computeAggregateSum(aggregateColumnIndex);
            }
            return new PipelineResult(sheet, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedData = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (line.isEmpty()) {
                    continue;
                }
                List<String> row = Arrays.asList(line.split(",", -1));
                parsedData.add(row);
            }
            return parsedData;
        }

        private void applyColumnSelection(List<Integer> indices) {
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                sheet.set(i, selectedRow);
            }
        }

        private void computeAggregateSum(int columnIndex) {
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(getValueOrDefault(row, columnIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }

        private String getValueOrDefault(List<String> row, int columnIndex) {
            return (columnIndex >= 0 && columnIndex < row.size()) ? row.get(columnIndex) : "";
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size() - 1; // Exclude header
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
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

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }
}