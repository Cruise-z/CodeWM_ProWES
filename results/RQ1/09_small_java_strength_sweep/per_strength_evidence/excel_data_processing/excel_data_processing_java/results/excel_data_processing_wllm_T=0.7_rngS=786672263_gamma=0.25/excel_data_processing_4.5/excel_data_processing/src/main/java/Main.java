
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
        // Run a deterministic in-memory demo pipeline and print nothing
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        return pipeline.selectColumns(0, 1, 2)
                     .filterEquals(0, "US")
                     .filterEquals(1, "Widget")
                     .filterNonEmpty(2)
                     .sortBy(2)
                     .aggregateSum(2)
                     .run();
    }

    private static class Pipeline {
        private List<List<String>> sheet = new ArrayList<>();
        private boolean[] columnsSelected = new boolean[0];
        private boolean sortConfigured = false;
        private boolean aggConfigured = false;
        private int aggregateColIdx = -1;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            for (String line : csvText.split("\\R")) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
        }

        public Pipeline selectColumns(int... indices) {
            columnsSelected = new boolean[sheet.get(0).size()];
            for (int index : indices) {
                if (index >= 0 && index < columnsSelected.length) {
                    columnsSelected[index] = true;
                }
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
                if (sheet.get(i).get(columnIndex).equals("")) {
                    sheet.remove(i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortConfigured = true;
            Collections.sort(sheet.subList(1, sheet.size()), // Skip header
                           (a, b) -> a.get(columnIndex).compareTo(b.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColIdx = columnIndex;
            aggregateSum = 0.0;
            for (int i = 1; i < sheet.size(); i++) { // Skip header
                try {
                    double value = Double.parseDouble(sheet.get(i).get(columnIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            aggConfigured = true;
            return this;
        }

        public PipelineResult run() {
            applyColumnSelection();
            applySorting();
            return new PipelineResult(sheet.subList(1, sheet.size()).size(), // filtered count excluding header
                                   aggConfigured ? aggregateSum : 0.0,
                                   exportCSV());
        }

        private void applyColumnSelection() {
            for (int r = 0; r < sheet.size(); r++) {
                sheet.set(r, selectedColumns(sheet.get(r)));
            }
        }

        private void applySorting() {
            if (sortConfigured) {
                // Sorting is applied within the `sortBy` method, so we do nothing extra here
            }
        }

        private List<String> selectedColumns(List<String> originalRow) {
            List<String> selectedRow = new ArrayList<>(columnsSelected.length);
            for (boolean sel : columnsSelected) {
                selectedRow.add("");
            }
            for (int idx = 0; idx < originalRow.size() && idx < columnsSelected.length; idx++) {
                if (columnsSelected[idx]) {
                    selectedRow.add(originalRow.get(idx));
                }
            }
            return selectedRow.stream()
                              .filter(col -> col != null || columnsSelected.length > 0)
                              .toList();
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < sheet.size(); r++) {
                for (int c = 0; c < sheet.get(r).size(); c++) {
                    sb.append(sheet.get(r).get(c));
                    if (c != sheet.get(r).size() - 1) {
                        sb.append(",");
                    }
                }
                if (r != sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    private static class PipelineResult {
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