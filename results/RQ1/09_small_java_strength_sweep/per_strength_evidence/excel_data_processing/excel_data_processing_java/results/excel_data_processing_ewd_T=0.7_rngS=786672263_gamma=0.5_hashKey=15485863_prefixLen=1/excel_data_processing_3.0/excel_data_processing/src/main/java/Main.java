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

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < 0 || index >= row.size()) {
                        throw new IndexOutOfBoundsException("Column index out of range");
                    }
                    newRow.add(row.get(index));
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = sheet.stream()
                    .filter(row -> value.equals(row.get(columnIndex)))
                    .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = sheet.stream()
                    .filter(row -> !row.get(columnIndex).isEmpty())
                    .toList();
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = sumColumn(sheet, columnIndex);
            return this;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double currentAggregateSum = sumConfigured ? aggregateSum : 0.0;
            String exportCsv = exportCSV(sheet);
            return new PipelineResult(filteredCount, currentAggregateSum, exportCsv);
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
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

    private static Sheet parseCSV(String csv) {
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            rows.add(Arrays.asList(line.split(",", -1))); // preserve empty cells
        }
        return new Sheet(rows.subList(1, rows.size()), rows.get(0));
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append(String.join(",", sheet.header)).append("\n");
        for (List<String> row : sheet.data) {
            csvBuilder.append(String.join(",", row)).append("\n");
        }
        return csvBuilder.toString().trim(); // no trailing newline
    }

    private record Sheet(List<List<String>> data, List<String> header) {}
}