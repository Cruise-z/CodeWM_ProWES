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

        private List<List<String>> sheet;
        private boolean isSumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.isSumConfigured = false;
            this.sumColumnIndex = -1;
        }

        public Pipeline selectColumns(int... indices) {
            for (List<String> row : sheet) {
                List<String> selectedColumns = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedColumns.add(row.get(index));
                    } else {
                        selectedColumns.add("");
                    }
                }
                row.clear();
                row.addAll(selectedColumns);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            for (int i = sheet.size() - 1; i > 0; i--) { // Skip header
                if (!value.equals(sheet.get(i).get(columnIndex))) {
                    sheet.remove(i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = sheet.size() - 1; i > 0; i--) { // Skip header
                if (sheet.get(i).get(columnIndex).isEmpty()) {
                    sheet.remove(i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet.subList(1, sheet.size()), Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.isSumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size() - 1; // Exclude header
            double aggregateSum = isSumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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

    private List<List<String>> parseCSV(String csv) {
        List<List<String>> result = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (line != null && !line.trim().isEmpty()) {
                result.add(Arrays.asList(line.split(",", -1)));
            }
        }
        return result;
    }

    private String exportCSV(List<List<String>> sheet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            for (int j = 0; j < sheet.get(i).size(); j++) {
                sb.append(sheet.get(i).get(j));
                if (j < sheet.get(i).size() - 1) {
                    sb.append(",");
                }
            }
            if (i < sheet.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private double sumColumn(List<List<String>> sheet, int columnIndex) {
        double sum = 0.0;
        for (int i = 1; i < sheet.size(); i++) { // Skip header
            try {
                sum += Double.parseDouble(sheet.get(i).get(columnIndex));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }
}