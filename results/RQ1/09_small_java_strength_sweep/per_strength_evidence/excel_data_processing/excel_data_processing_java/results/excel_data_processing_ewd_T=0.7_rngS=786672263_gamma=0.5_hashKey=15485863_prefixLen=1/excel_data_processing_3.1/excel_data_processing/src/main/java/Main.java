import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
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
        Pipeline pipeline = new Pipeline(demoCsvFixture)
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
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = sheet.stream()
                    .filter(row -> columnIndex >= 0 && columnIndex < row.size())
                    .filter(row -> value.equals(row.get(columnIndex)))
                    .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = sheet.stream()
                    .filter(row -> columnIndex >= 0 && columnIndex < row.size())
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
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size()) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double resultAggregateSum = sumConfigured ? aggregateSum : 0.0;
            String exportCsv = exportCSV(sheet);
            return new PipelineResult(filteredCount, resultAggregateSum, exportCsv);
        }

        private Sheet parseCSV(String csv) {
            List<Sheet.Row> rows = new ArrayList<>();
            String[] lines = csv.split("\r?\n");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    rows.add(new Sheet.Row(Arrays.asList(line.split(","))));
                }
            }
            return new Sheet(rows);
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

        private record Sheet(List<Row> rows) {
            record Row(List<String> cells) {}
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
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
}