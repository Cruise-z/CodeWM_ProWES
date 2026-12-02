import java.util.ArrayList;
import java.util.Arrays;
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
        // Runs the demo pipeline and returns normally without external IO or System.exit.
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
        private int? aggregateColumnIndex = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                selectedColumns.add(newRow);
            }
            sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = sheet.stream()
                    .filter(row -> columnIndex < row.size() && row.get(columnIndex).equals(value))
                    .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = sheet.stream()
                    .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                    .toList();
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet.sort(Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = 0.0;
            if (aggregateColumnIndex != null) {
                aggregateSum = sumColumn(sheet, aggregateColumnIndex);
            }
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> result = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] cells = line.split(",", -1);
                result.add(Arrays.asList(cells));
            }
        }
        return result;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                sb.append(row.get(i));
                if (i < row.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("\n");
        }
        // Remove the trailing newline
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            if (col < row.size()) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }
        return sum;
    }
}