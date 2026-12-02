
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";

    public static void main(String[] args) {
        // Run a deterministic in-memory demo pipeline and return normally
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
        return pipeline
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
        private boolean sumConfigured = false;
        private int sumColumn = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : this.sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                newSheet.add(newRow);
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : this.sheet) {
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : this.sheet) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(this.sheet, (a, b) -> {
                String cellA = (a.size() > columnIndex) ? a.get(columnIndex) : "";
                String cellB = (b.size() > columnIndex) ? b.get(columnIndex) : "";
                return cellA.compareTo(cellB);
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumn = columnIndex;
            this.sumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = this.sheet.size();
            double aggregateSum = this.sumConfigured ? sumColumn(sumColumn) : 0.0;
            String exportCSV = exportCSV(this.sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : this.sheet) {
                if (row.size() > columnIndex) {
                    try {
                        sum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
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

    private static List<List<String>> parseCSV(String csvText) {
        String[] lines = csvText.split("\r?\n");
        List<List<String>> sheet = new ArrayList<>();
        for (String line : lines) {
            if (!line.isEmpty()) {
                sheet.add(Arrays.asList(line.split(",")));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            List<String> row = sheet.get(i);
            for (int j = 0; j < row.size(); j++) {
                csvBuilder.append(row.get(j));
                if (j < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            if (i < sheet.size() - 1) {
                csvBuilder.append("\n");
            }
        }
        return csvBuilder.toString();
    }
}