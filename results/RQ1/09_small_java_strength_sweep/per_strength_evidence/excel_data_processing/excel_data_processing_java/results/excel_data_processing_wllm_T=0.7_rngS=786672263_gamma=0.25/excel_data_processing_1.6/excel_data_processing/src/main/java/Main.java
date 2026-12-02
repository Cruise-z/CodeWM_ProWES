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

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            sumConfigured = false;
            sumColumnIndex = -1;
            aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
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
            sheet = newSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(getCellValue(row, columnIndex))) {
                    newSheet.add(row);
                }
            }
            sheet = newSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!"".equals(getCellValue(row, columnIndex))) {
                    newSheet.add(row);
                }
            }
            sheet = newSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> getCellValue(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(getCellValue(row, columnIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, sumConfigured ? aggregateSum : 0.0);
        }

        private String getCellValue(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size();
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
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
        String[] lines = csv.split("\\r?\\n");
        List<List<String>> sheet = new ArrayList<>();
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                sheet.add(Arrays.asList(line.split(",")));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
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
}