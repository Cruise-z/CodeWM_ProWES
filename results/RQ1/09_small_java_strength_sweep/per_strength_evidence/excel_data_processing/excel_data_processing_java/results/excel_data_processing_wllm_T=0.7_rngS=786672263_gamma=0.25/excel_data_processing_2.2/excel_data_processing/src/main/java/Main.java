import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    private static final String DEMO_CSV_FIXTURE = 
        "region,product,qty,price\n" +
        "US,Widget,3,9.99\n" +
        "EU,Widget,2,8.50\n" +
        "US,Gadget,,12.00\n" +
        "US,Widget,foo,7.25\n" +
        "APAC,Widget,5,8.00\n" +
        "US,Widget,1,";

    public static void main(String[] args) {
        // Entry point; runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // Builds and runs the demo pipeline on a fixed CSV fixture; returns a deterministic PipelineResult.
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
        private boolean aggregateConfigured = false;
        private int aggregateIndex = -1;
        private boolean sortByConfigured = false;
        private int sortIndex = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int index : indices) {
                sheet = selectColumns(sheet, index);
            }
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
            sortByConfigured = true;
            sortIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateConfigured = true;
            aggregateIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sortByConfigured) {
                sheet = sortBy(sheet, sortIndex);
            }

            double aggregateSum = aggregateConfigured ? sumColumn(sheet, aggregateIndex) : 0.0;
            int filteredCount = sheet.size();

            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsed = new ArrayList<>();
            for (String line : csvText.split("\r?\n")) {
                if (line.isEmpty()) {
                    continue;
                }
                parsed.add(Arrays.asList(line.split(",", -1)));
            }
            return parsed.subList(1, parsed.size()); // Skip header
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (!sheet.isEmpty()) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }

        private static List<List<String>> selectColumns(List<List<String>> sheet, int index) {
            if (index < 0 || index >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Invalid column index: " + index);
            }
            List<List<String>> selected = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>(List.of(row.get(index)));
                selected.add(newRow);
            }
            return selected;
        }

        private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(col))) {
                    filtered.add(row);
                }
            }
            return filtered;
        }

        private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    filtered.add(row);
                }
            }
            return filtered;
        }

        private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> sorted = new ArrayList<>(sheet);
            Collections.sort(sorted, Comparator.comparing(list -> list.get(col) == null ? "" : list.get(col)));
            return sorted;
        }

        private static double sumColumn(List<List<String>> sheet, int col) {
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