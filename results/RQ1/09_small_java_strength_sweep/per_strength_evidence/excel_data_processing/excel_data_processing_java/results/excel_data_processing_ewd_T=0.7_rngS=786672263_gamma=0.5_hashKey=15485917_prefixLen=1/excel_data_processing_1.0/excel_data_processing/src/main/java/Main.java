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
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
        }

        public Pipeline selectColumns(int... indices) {
            this.sheet = selectColumns(this.sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = sortBy(this.sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> resultSheet = new ArrayList<>(this.sheet);
            if (sumConfigured) {
                double aggregateSum = sumColumn(resultSheet, sumColumnIndex);
                return new PipelineResult(resultSheet, aggregateSum);
            }
            return new PipelineResult(resultSheet, 0.0);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\\r?\\n");
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : lines) {
                parsedSheet.add(Arrays.asList(line.split(",", -1)));
            }
            // Drop trailing empty lines if any
            while (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).stream().allMatch(String::isEmpty)) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            // Remove the last newline character
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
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
                if (row.size() > col && row.get(col).equals(value)) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > col && !row.get(col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> sortedSheet = new ArrayList<>(sheet);
            Collections.sort(sortedSheet, Comparator.comparing(row -> row.size() > col ? row.get(col) : ""));
            return sortedSheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (row.size() > col) {
                    try {
                        sum += Double.parseDouble(row.get(col));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(rows);
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            // Remove the last newline character
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }
    }
}