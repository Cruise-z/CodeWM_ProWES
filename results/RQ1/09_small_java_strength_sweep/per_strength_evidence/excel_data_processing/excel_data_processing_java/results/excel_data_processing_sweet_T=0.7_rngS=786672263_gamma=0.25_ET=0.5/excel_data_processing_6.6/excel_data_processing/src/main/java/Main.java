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
            Sheets.sort(sheets, Comparator.comparing(row -> getValueOrDefault(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            isSumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            PipelineResult result = new PipelineResult();
            result.rows = new ArrayList<>(sheets);
            result.filteredCount = sheets.size();
            if (isSumConfigured) {
                result.aggregateSum = sumColumn(sumColumnIndex);
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (List<String> row : sheets) {
                for (int i = 0; i < row.size(); i++) {
                    stringBuilder.append(row.get(i));
                    if (i != row.size() - 1) {
                        stringBuilder.append(",");
                    }
                }
                stringBuilder.append("\n");
            }
            if (!sheets.isEmpty()) {
                stringBuilder.deleteCharAt(stringBuilder.length() - 1); // Remove trailing newline
            }
            result.exportCSV = stringBuilder.toString();
            return result;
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
    }

    class PipelineResult {
        public int filteredCount;
        public double aggregateSum;
        public String exportCSV;
        private List<List<String>> rows;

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

    private static List<List<String>> parseCSV(String csvText) {
        String[] lines = csvText.split("(\r|\r|\r\n)+");
        List<List<String>> result = new ArrayList<>();
        for (String line : lines) {
            if(!line.trim().isEmpty()){ // Ignore empty lines including the potential trailing ones
                result.add(Arrays.asList(line.split(",", -1))); // -1 to handle zero padding
            }
        }
        return result;
    }
}