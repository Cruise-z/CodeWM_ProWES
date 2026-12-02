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

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = new ArrayList<>(rows);
        }

        public List<String> getRow(int index) {
            return rows.get(index);
        }

        public int getRowCount() {
            return rows.size();
        }

        public void addRow(List<String> row) {
            rows.add(row);
        }

        public void removeRow(int index) {
            rows.remove(index);
        }

        public void sort(Comparator<List<String>> comparator) {
            Collections.sort(rows, comparator);
        }

        public Sheet copy() {
            return new Sheet(new ArrayList<>(this.rows));
        }

        public static Sheet fromCSV(String csv) {
            String[] lines = csv.split("\r?\n");
            List<List<String>> rows = new ArrayList<>();
            for (String line : lines) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] cells = line.split(",", -1);
                rows.add(Arrays.asList(cells));
            }
            return new Sheet(rows);
        }

        public String toCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }

    static class Pipeline {
        private final Sheet sheet;
        private final List<Integer> selectedColumns = new ArrayList<>();
        private final List<Filter> filters = new ArrayList<>();
        private Integer sortByColumnIndex = null;
        private Integer aggregateColumnIndex = null;

        public Pipeline(String csvText) {
            this.sheet = Sheet.fromCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            selectedColumns.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filters.add((sheet, index) -> sheet.getRow(index).get(columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filters.add((sheet, index) -> !sheet.getRow(index).get(columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumnIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> workingRows = new ArrayList<>(sheet.rows);

            if (!selectedColumns.isEmpty()) {
                workingRows = selectColumnsFromRows(workingRows, selectedColumns);
            }

            workingRows = applyFiltersToRows(workingRows, filters);

            if (sortByColumnIndex != null) {
                Collections.sort(workingRows, Comparator.comparing(row -> row.get(sortByColumnIndex)));
            }

            double aggregateSum = 0.0;
            if (aggregateColumnIndex != null) {
                aggregateSum = sumColumn(workingRows, aggregateColumnIndex);
            }

            return new PipelineResult(workingRows, aggregateSum);
        }

        private List<List<String>> selectColumnsFromRows(List<List<String>> rows, List<Integer> indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selected = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selected.add(row.get(index));
                    } else {
                        selected.add("");
                    }
                }
                result.add(selected);
            }
            return result;
        }

        private List<List<String>> applyFiltersToRows(List<List<String>> rows, List<Filter> filters) {
            List<List<String>> result = new ArrayList<>(rows);
            for (int i = result.size() - 1; i >= 0; i--) {
                for (Filter filter : filters) {
                    if (!filter.apply(sheet, i)) {
                        result.remove(i);
                        break;
                    }
                }
            }
            return result;
        }

        private double sumColumn(List<List<String>> rows, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                try {
                    double value = Double.parseDouble(row.get(columnIndex));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        interface Filter {
            boolean apply(Sheet sheet, int rowIndex);
        }
    }

    static class PipelineResult {
        private final Sheet sheet;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.sheet = new Sheet(rows);
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return sheet.getRowCount();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return sheet.toCSV();
        }
    }
}