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
                return getStringFromIndex(o1, col).compareTo(getStringFromIndex(o2, col));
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
                } catch (NumberFormatException ignored) {
                    // skip non-parseable values
                }
            }
        }
        return sum;
    }

    private static String[] extractHeaders(List<String> headers, int... indices) {
        String[] selectedHeaders = new String[indices.length];
        for (int i = 0; i < indices.length; i++) {
            selectedHeaders[i] = headers.get(indices[i]);
        }
        return selectedHeaders;
    }

    private static String getStringFromIndex(List<String> row, int index) {
        return (row.size() > index && row.get(index) != null) ? row.get(index) : "";
    }

    private static class Sheet {
        public List<List<String>> rows;
        public List<String> headers;

        public Sheet(List<List<String>> rows, List<String> headers) {
            this.rows = rows;
            this.headers = headers;
        }
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private List<String> headers;
        private Integer[] selectedIndices = null;
        private List<Integer> filterEqualsColIdxAndValues = new ArrayList<>();
        private List<Integer> filterNonEmptyColIdx = new ArrayList<>();
        private Integer sortColIdx = null;
        private Integer sumColIdx = null;

        public Pipeline(String csvText) {
            Sheet parsedSheet = parseCSV(csvText);
            this.rows = parsedSheet.rows;
            this.headers = parsedSheet.headers;
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filterEqualsColIdxAndValues.addAll(Arrays.asList(columnIndex, Integer.parseInt(value)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filterNonEmptyColIdx.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortColIdx = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumColIdx = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                Sheet sheetAfterSelect = selectColumns(new Sheet(this.rows, this.headers), selectedIndices);
                this.rows = sheetAfterSelect.rows;
                this.headers = sheetAfterSelect.headers;
            }

            for (int i = 0; i < filterEqualsColIdxAndValues.size(); i += 2) {
                Sheet sheetAfterEqualsFilter =
                        filterEquals(new Sheet(this.rows, this.headers),
                                     filterEqualsColIdxAndValues.get(i),
                                     String.valueOf(filterEqualsColIdxAndValues.get(i + 1)));
                this.rows = sheetAfterEqualsFilter.rows;
            }

            for (Integer index : filterNonEmptyColIdx) {
                Sheet sheetAfterNonNullFilter =
                        filterNonEmpty(new Sheet(this.rows, this.headers), index);
                this.rows = sheetAfterNonNullFilter.rows;
            }

            if (sortColIdx != null) {
                Sheet sheetAfterSort = sortBy(new Sheet(this.rows, this.headers), sortColIdx);
                this.rows = sheetAfterSort.rows;
            }

            double aggregateSum = sumColIdx != null ? sumColumn(new Sheet(this.rows, this.headers), sumColIdx) : 0.0;

            String exportCSV = exportCSV(new Sheet(this.rows, this.headers));

            return new PipelineResult(this.rows.size(), aggregateSum, exportCSV);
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