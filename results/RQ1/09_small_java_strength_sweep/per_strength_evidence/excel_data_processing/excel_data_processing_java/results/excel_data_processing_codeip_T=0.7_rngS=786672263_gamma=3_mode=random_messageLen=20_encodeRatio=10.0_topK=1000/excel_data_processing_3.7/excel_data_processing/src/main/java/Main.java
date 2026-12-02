import java.util.ArrayList;
import java.util.Arrays;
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

    private List<List<String>> sheet;

    public static void main(String[] args) {
        Main demo = new Main();
        demo.demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(Main.demoCsvFixture);
        return pipeline.selectColumns(0, 1, 2)
                      .filterEquals(0, "US")
                      .filterEquals(1, "Widget")
                      .filterNonEmpty(2)
                      .sortBy(2)
                      .aggregateSum(2)
                      .run();
    }

    private static Sheet parseCSV(String csvText) {
        List<List<String>> sheet = new ArrayList<>();
        for (String line : csvText.trim().split("(?:\\r?\\n)+")) {
            sheet.add(Arrays.asList(line.split(",", -1)));
        }
        return new Sheet(sheet.subList(1, sheet.size()), sheet.get(0));
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.join(",", sheet.headers));
        sb.append('\n');
        for (List<String> row : sheet.rows) {
            sb.append(String.join(",", row));
            sb.append('\n');
        }
        return sb.toString().trim();
    }

    private static Sheet selectColumns(Sheet sheet, int... indices) {
        List<List<String>> selectedRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    newRow.add(row.get(index));
                } else {
                    throw new IndexOutOfBoundsException("Invalid column index");
                }
            }
            selectedRows.add(newRow);
        }
        return new Sheet(selectedRows, Arrays.asList(extractHeaders(sheet.headers, indices)));
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (row.size() > col && row.get(col).equals(value)) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows, sheet.headers);
    }

    private static Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = new ArrayList<>();
        for (List<String> row : sheet.rows) {
            if (row.size() > col && !row.get(col).isEmpty()) {
                filteredRows.add(row);
            }
        }
        return new Sheet(filteredRows, sheet.headers);
    }

    private static Sheet sortBy(Sheet sheet, int col) {
        sheet.rows.sort(new Comparator<List<String>>() {
            @Override
            public int compare(List<String> o1, List<String> o2) {
                return getStringFromIndexOrDefault(o1, col).compareTo(getStringFromIndexOrDefault(o2, col));
            }

            private String getStringFromIndexOrDefault(List<String> row, int idx) {
                return idx >= 0 && idx < row.size() ? row.get(idx) : "";
            }
        });
        return sheet;
    }

    private static double sumColumn(Sheet sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet.rows) {
            if (row.size() > col) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException ignored) {}
            }
        }
        return sum;
    }

    private static String[] extractHeaders(List<String> headers, int... indices) {
        String[] selectedHeaders = new String[indices.length];
        for (int i = 0; i < indices.length; i++) {
            selectedHeaders[i] = indices[i] >= 0 && indices[i] < headers.size() ? headers.get(indices[i]) : "";
        }
        return selectedHeaders;
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private List<String> headers;
        private Integer[] selectedIndices = null;
        private List<Filter> filters = new ArrayList<>();
        private Integer sortCol = null;
        private Integer aggregateCol = null;

        public Pipeline(String csvText) {
            Sheet parsed = parseCSV(csvText);
            this.rows = parsed.rows;
            this.headers = parsed.headers;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filters.add((sheet) -> filterEquals(sheet, columnIndex, value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filters.add((sheet) -> filterNonEmpty(sheet, columnIndex));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            Sheet processed = new Sheet(this.rows, headers);
            
            if (selectedIndices != null) {
                processed = selectColumns(processed, selectedIndices);
            }

            for (Filter filter : filters) {
                processed = filter.apply(processed);
            }

            if (sortCol != null) {
                sortBy(processed, sortCol.intValue());
            }

            double aggregatedSum = aggregateCol != null ? sumColumn(processed, aggregateCol.intValue()) : 0.0;

            String exportCSV = exportCSV(processed);
            int filteredCount = processed.rows.size();
            
            return new PipelineResult(filteredCount, aggregatedSum, exportCSV);
        }

        interface Filter {
            Sheet apply(Sheet sheet);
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

    private static class Sheet {
        public List<List<String>> rows;
        public List<String> headers;

        public Sheet(List<List<String>> rows, List<String> headers) {
            this.rows = rows;
            this.headers = headers;
        }
    }
}