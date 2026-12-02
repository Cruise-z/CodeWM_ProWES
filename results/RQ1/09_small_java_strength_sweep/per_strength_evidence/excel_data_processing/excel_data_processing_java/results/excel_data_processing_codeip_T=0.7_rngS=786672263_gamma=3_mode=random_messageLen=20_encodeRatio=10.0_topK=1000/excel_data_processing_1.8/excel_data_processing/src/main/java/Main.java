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
        // Run the demo pipeline and print the results for debugging
        PipelineResult result = demoPipeline();
        System.out.println("Filtered Count: " + result.getFilteredCount());
        System.out.println("Aggregate Sum: " + result.getAggregateSum());
        System.out.println("Export CSV: \n" + result.getExportCSV());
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
        private List<List<String>> rows;
        private Integer sumColumnIndex = null;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedRows.add(selectedRow);
            }
            this.rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.rows.sort(new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    if (columnIndex >= 0 && columnIndex < o1.size() && columnIndex < o2.size()) {
                        return o1.get(columnIndex).compareTo(o2.get(columnIndex));
                    }
                    return 0;
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = 0.0;
            if (sumColumnIndex != null) {
                for (List<String> row : rows) {
                    try {
                        double value = Double.parseDouble(row.get(sumColumnIndex));
                        aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            String csvSnapshot = exportCSV();
            return new PipelineResult(rows.size(), aggregateSum, csvSnapshot);
        }

        private String exportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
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
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csvText.split("(?:\\r?\\n)+");
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            rows.add(Arrays.asList(cells));
        }
        // Drop only trailing empty lines
        while (!rows.isEmpty() && rows.get(rows.size() - 1).stream().allMatch(String::isEmpty)) {
            rows.remove(rows.size() - 1);
        }
        return rows;
    }
}