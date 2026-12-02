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
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedRows.add(newRow);
            }
            this.rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.size() > columnIndex && value.equals(row.get(columnIndex))) {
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
                public int compare(List<String> o1, List<String> o2) {
                    String val1 = o1.size() > columnIndex ? o1.get(columnIndex) : "";
                    String val2 = o2.size() > columnIndex ? o2.get(columnIndex) : "";
                    return val1.compareTo(val2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : rows) {
                if (row.size() > columnIndex) {
                    try {
                        double value = Double.parseDouble(row.get(columnIndex));
                        this.aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(rows, sumConfigured ? aggregateSum : 0.0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        String[] lines = csvText.split("\\r?\\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] cells = line.split(",", -1);
                rows.add(Arrays.asList(cells));
            }
        }
        return rows;
    }
}