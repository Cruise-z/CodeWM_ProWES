import java.util.ArrayList;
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
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
        
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
            sumConfigured = false;
            sumColumnIndex = -1;
            aggregateSum = 0.0;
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
            rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows = filter(rows, columnIndex, cell -> value.equals(cell));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows = filter(rows, columnIndex, cell -> !"".equals(cell));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, Comparator.comparing(row -> {
                if (columnIndex >= 0 && columnIndex < row.size()) {
                    return row.get(columnIndex);
                }
                return "";
            }));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : rows) {
                try {
                    aggregateSum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult();
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    String[] cells = line.split(",");
                    List<String> row = new ArrayList<>();
                    for (String cell : cells) {
                        row.add(cell.trim());
                    }
                    parsedRows.add(row);
                }
            }
            return parsedRows;
        }

        private String exportCSV() {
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

        private int getFilteredCount() {
            return rows.size();
        }

        private List<List<String>> filter(List<List<String>> rows, int columnIndex, FilterPredicate predicate) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && predicate.test(row.get(columnIndex))) {
                    filteredRows.add(row);
                }
            }
            return filteredRows;
        }

        private interface FilterPredicate {
            boolean test(String cell);
        }

        public class PipelineResult {
            private final int filteredCount;
            private final String exportCSV;

            private PipelineResult() {
                this.filteredCount = getFilteredCount();
                this.exportCSV = exportCSV();
            }

            public int getFilteredCount() {
                return filteredCount;
            }

            public double getAggregateSum() {
                return sumConfigured ? aggregateSum : 0.0;
            }

            public String getExportCSV() {
                return exportCSV;
            }
        }
    }
}