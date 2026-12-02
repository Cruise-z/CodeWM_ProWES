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
            double aggregateSum = this.sumConfigured ? sumColumn(resultSheet, this.sumColumnIndex) : 0.0;
            return new PipelineResult(resultSheet, aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    sheet.add(Arrays.asList(line.split(",")));
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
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
                if (value.equals(row.get(col))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(col)));
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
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

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size();
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
        }

        public int getFilteredCount() {
            return this.filteredCount;
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return this.exportCSV;
        }

        private String exportCSV(List<List<String>> sheet) {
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
}