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

    class Pipeline {

        private List<List<String>> sheets;
        private boolean isSumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            sheets = parseCSV(csvText);
            isSumConfigured = false;
            sumColumnIndex = -1;
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < sheets.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < sheets.get(i).size()) {
                        newRow.add(sheets.get(i).get(index));
                    } else {
                        newRow.add("");
                    }
                }
                sheets.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheets.removeIf(row -> !getValueOrDefault(row, columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheets.removeIf(row -> getValueOrDefault(row, columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheets, Comparator.comparing(row -> getValueOrDefault(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            isSumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheets.size();
            double aggregateSum = isSumConfigured ? sumColumn(sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(new ArrayList<>(sheets));
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private static String getValueOrDefault(List<String> row, int index) {
            return index >= 0 && index < row.size() ? row.get(index) : "";
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheets) {
                try {
                    sum += Double.parseDouble(getValueOrDefault(row, columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.replace("\r\n", "\n").split("\n");
            for (String line : lines) {
                // Trim leading and trailing commas
                String trimmedLine = line.replaceAll("(^,|,$)", "");
                // Replace two consecutive commas with empty strings in-between
                trimmedLine = trimmedLine.replaceAll(",,", ",,");
                // Split into cells, allowing for empty strings between commas
                String[] cells = trimmedLine.split(",", -1);
                result.add(Arrays.asList(cells));
            }
            if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
                result.remove(result.size() - 1);
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                joinCellsIntoRow(sb, row);
            }
            sb.setLength(sb.length() - 1); // Remove trailing newline
            return sb.toString();
        }

        private static void joinCellsIntoRow(StringBuilder sb, List<String> row) {
            for (int i = 0; i < row.size(); i++) {
                sb.append(row.get(i));
                if (i < row.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("\n");
        }
    }

    class PipelineResult {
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