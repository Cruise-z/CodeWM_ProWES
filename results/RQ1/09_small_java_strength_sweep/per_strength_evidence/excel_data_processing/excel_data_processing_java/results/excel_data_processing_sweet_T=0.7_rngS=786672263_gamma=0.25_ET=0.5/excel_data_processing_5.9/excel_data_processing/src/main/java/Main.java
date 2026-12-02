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
            PipelineResult result = new PipelineResult();
            result.rows = new ArrayList<>(sheets);
            result.filteredCount = sheets.size();
            if (isSumConfigured) {
                result.aggregateSum = sumColumn(sumColumnIndex);
            }
            return result;
        }

        private String parseCsvToCell(String row, int idx) {
            try {
                return row.split(",", -1)[idx];
            } catch (ArrayIndexOutOfBoundsException e) {
                return "";
            }
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.replace("\r\n", "\n").split("\n");
            for (String line : lines) {
                // Avoid adding empty lines (e.g., trailing line break in fixture CSV)
                if (!line.isEmpty()) {
                    result.add(Arrays.asList(line.split(",")));
                }
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                joinCells(stringBuilder, sheet.get(i));
                if (i != sheet.size() - 1) {
                    stringBuilder.append("\n");
                }
            }
            return stringBuilder.toString();
        }

        private void joinCells(StringBuilder builder, List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                builder.append(list.get(i));
                if (i != list.size() - 1) {
                    builder.append(",");
                }
            }
        }

        private String getValueOrDefault(List<String> row, int idx) {
            try {
                return row.get(idx);
            } catch (IndexOutOfBoundsException e) {
                return "";
            }
        }

        private double sumColumn(int index) {
            double sum = 0.0;
            for (List<String> row : sheets) {
                try {
                    sum += Double.parseDouble(getValueOrDefault(row, index));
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
        public List<List<String>> rows;

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCSV(rows);
        }
    }
}