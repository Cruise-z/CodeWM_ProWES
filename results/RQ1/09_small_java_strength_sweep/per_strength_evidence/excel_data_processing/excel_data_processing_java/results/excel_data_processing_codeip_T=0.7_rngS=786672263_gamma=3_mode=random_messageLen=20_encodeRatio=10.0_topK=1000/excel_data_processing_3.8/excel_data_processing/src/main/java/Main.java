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

            String getStringFromIndexOrDefault(List<String> row, int idx) {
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
                } catch (NumberFormatException ignored) {
                    // skip non-parseable values
                }
            }
        }
        return sum;
    }

    private static String[] extractHeaders(List<String> headers, int[] indices) {
        String[] selectedHeaders = new String[indices.length];
        for (int i = 0; i < indices.length; i++) {
            selectedHeaders[i] = headers.get(indices[i]);
        }
        return selectedHeaders;
    }

    public static class Sheet {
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
        private List<int[]> selectedIndices = new ArrayList<>();
        private List<int[]> filteredIndices = new ArrayList<>();
        private Integer sortCol;
        private Integer sumCol;
        private String demoCsv;

        public Pipeline(String csvText) {
            Sheet parsed = parseCSV(csvText);
            this.rows = parsed.rows;
            this.headers = parsed.headers;
            this.demoCsv = csvText;
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filteredIndices.add(new int[]{columnIndex, Arrays.asList(value).hashCode()});
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filteredIndices.add(new int[]{columnIndex, Arrays.asList("").hashCode()});
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            Sheet currentSheet = new Sheet(new ArrayList<>(this.rows), this.headers);
            
            if (!selectedIndices.isEmpty()) {
                currentSheet = selectColumns(currentSheet, getUniqueSortedIndices().toArray(new Integer[0]));
            }
        
            for (int[] indexPair : filteredIndices) {
                currentSheet = applyFilter(currentSheet, indexPair[0], indexPair[1] == Arrays.asList("").hashCode());
            }
        
            if (sortCol != null) {
                currentSheet = sortBy(currentSheet, sortCol);
            }
        
            double aggregatedSum = sumCol != null ? sumColumn(currentSheet, sumCol) : 0.0;
            String exportCSV = exportCSV(currentSheet);
            
            return new PipelineResult(currentSheet.rows.size(), aggregatedSum, exportCSV);
        }

        private List<Integer> getUniqueSortedIndices() {
            selectedIndices.sort(Integer::compare);
            selectedIndices = removeDuplicates(selectedIndices);
            List<Integer> uniqueIndices = new ArrayList<>();
            for (int index : selectedIndices) {
                uniqueIndices.add(index);
            }
            return uniqueIndices;
        }

        private List<int[]> removeDuplicates(List<int[]> selectedIndices) {
            for (int i = 0; i < selectedIndices.size(); i++) {
                for (int j = i + 1; j < selectedIndices.size(); j++) {
                    if (selectedIndices.get(i)[0] == selectedIndices.get(j)[0]) {
                        selectedIndices.remove(j);
                    }
                }
            }
            return selectedIndices;
        }

        private static Sheet applyFilter(Sheet sheet, int col, boolean filterNonEmpty) {
            if (filterNonEmpty) {
                return filterNonEmpty(sheet, col);
            }
            String value = Arrays.toString(sheet.headers.get(col).getBytes()).replaceAll("[\\[\\]]", "");
            return filterEquals(sheet, col, value);
        }
    }

    public static class PipelineResult {
        public int filteredCount;
        public double aggregateSum;
        public String exportCSV;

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