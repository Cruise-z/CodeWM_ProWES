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
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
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
        private Integer[] selectedIndices = null;
        private List<Integer> filterColumnIndices = new ArrayList<>();
        private List<String> filterValues = new ArrayList<>();
        private List<Integer> nonEmptyColumnIndices = new ArrayList<>();
        private Integer sortByIndex = null;
        private Integer sumColumnIndex = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filterColumnIndices.add(columnIndex);
            filterValues.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            nonEmptyColumnIndices.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSheet = applySelection(sheet);
            filteredSheet = applyFiltering(filteredSheet);
            filteredSheet = applySorting(filteredSheet);

            int filteredCount = filteredSheet.size();
            double aggregateSum = (sumColumnIndex != null) ? sumColumn(filteredSheet, sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(filteredSheet);

            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedSheet = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");

            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",", -1);
                    parsedSheet.add(Arrays.asList(cells));
                }
            }

            // Drop trailing empty line if exists
            if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }

            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }

            // Remove trailing newline
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1);
            }

            return csvBuilder.toString();
        }

        private List<List<String>> applySelection(List<List<String>> sheet) {
            if (selectedIndices == null) {
                return sheet;
            }

            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : selectedIndices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedSheet.add(newRow);
            }
            return selectedSheet;
        }

        private List<List<String>> applyFiltering(List<List<String>> sheet) {
            List<List<String>> filteredSheet = new ArrayList<>(sheet);
            for (int i = 0; i < filterColumnIndices.size(); i++) {
                int columnIndex = filterColumnIndices.get(i);
                String value = filterValues.get(i);
                filteredSheet = filterEquals(filteredSheet, columnIndex, value);
            }

            for (int columnIndex : nonEmptyColumnIndices) {
                filteredSheet = filterNonEmpty(filteredSheet, columnIndex);
            }

            return filteredSheet;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && value.equals(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> applySorting(List<List<String>> sheet) {
            if (sortByIndex == null || sortByIndex < 0 || sortByIndex >= sheet.get(0).size()) {
                return sheet;
            }

            List<List<String>> sortedSheet = new ArrayList<>(sheet);
            sortedSheet.sort(Comparator.comparing(row -> row.get(sortByIndex)));
            return sortedSheet;
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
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
}