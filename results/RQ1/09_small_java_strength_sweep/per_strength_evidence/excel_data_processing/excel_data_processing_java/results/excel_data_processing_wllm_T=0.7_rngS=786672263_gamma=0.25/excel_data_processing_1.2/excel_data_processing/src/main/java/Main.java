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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            if (!line.isEmpty()) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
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
        // Remove the trailing newline
        return csvBuilder.length() > 0 ? csvBuilder.substring(0, csvBuilder.length() - 1) : "";
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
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

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (col >= 0 && col < row.size() && row.get(col).equals(value)) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (col >= 0 && col < row.size() && !row.get(col).isEmpty()) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        List<List<String>> sortedSheet = new ArrayList<>(sheet);
        Collections.sort(sortedSheet, new Comparator<List<String>>() {
            @Override
            public int compare(List<String> o1, List<String> o2) {
                String cell1 = o1.get(col);
                String cell2 = o2.get(col);
                return cell1.compareTo(cell2);
            }
        });
        return sortedSheet;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                if (col >= 0 && col < row.size()) {
                    sum += Double.parseDouble(row.get(col));
                }
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }

    public static class Pipeline {

        private List<List<String>> sheet;
        private boolean[] selectedColumns;
        private List<Integer> filterEqualsColumns;
        private List<String> filterEqualsValues;
        private List<Integer> filterNonEmptyColumns;
        private Integer sortByColumn;
        private Integer aggregateSumColumn;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            Arrays.fill(selectedColumns, true);
            this.filterEqualsColumns = new ArrayList<>();
            this.filterEqualsValues = new ArrayList<>();
            this.filterNonEmptyColumns = new ArrayList<>();
            this.sortByColumn = null;
            this.aggregateSumColumn = null;
        }

        public Pipeline selectColumns(int... indices) {
            Arrays.fill(selectedColumns, false);
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filterEqualsColumns.add(columnIndex);
            filterEqualsValues.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filterNonEmptyColumns.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> currentSheet = new ArrayList<>(sheet);

            // Select columns
            if (selectedColumns != null) {
                currentSheet = selectColumns(currentSheet, getSelectedIndices());
            }

            // Filter equals
            for (int i = 0; i < filterEqualsColumns.size(); i++) {
                currentSheet = filterEquals(currentSheet, filterEqualsColumns.get(i), filterEqualsValues.get(i));
            }

            // Filter non-empty
            for (Integer columnIndex : filterNonEmptyColumns) {
                currentSheet = filterNonEmpty(currentSheet, columnIndex);
            }

            // Sort by
            if (sortByColumn != null) {
                currentSheet = sortBy(currentSheet, sortByColumn);
            }

            // Aggregate sum
            double aggregateSum = aggregateSumColumn != null ? sumColumn(currentSheet, aggregateSumColumn) : 0.0;

            return new PipelineResult(currentSheet, aggregateSum);
        }

        private int[] getSelectedIndices() {
            List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < selectedColumns.length; i++) {
                if (selectedColumns[i]) {
                    indices.add(i);
                }
            }
            return indices.stream().mapToInt(i -> i).toArray();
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
}