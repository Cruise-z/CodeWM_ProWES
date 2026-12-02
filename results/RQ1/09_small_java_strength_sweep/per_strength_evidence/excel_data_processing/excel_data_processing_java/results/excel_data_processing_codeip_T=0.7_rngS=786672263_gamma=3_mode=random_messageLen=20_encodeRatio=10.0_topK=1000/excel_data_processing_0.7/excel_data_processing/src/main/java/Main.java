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
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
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
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    if (columnIndex < row1.size() && columnIndex < row2.size()) {
                        return row1.get(columnIndex).compareTo(row2.get(columnIndex));
                    } else if (columnIndex < row1.size()) {
                        return -1;
                    } else {
                        return 1;
                    }
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? sumColumn(sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : rows) {
                if (columnIndex < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }

        private String exportCSV(List<List<String>> rows) {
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

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("(?<!\\r)\\n");
            List<List<String>> rows = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                rows.add(Arrays.asList(cells));
            }
            // Drop only trailing empty line(s)
            while (!rows.isEmpty() && rows.get(rows.size() - 1).isEmpty()) {
                rows.remove(rows.size() - 1);
            }
            return rows;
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