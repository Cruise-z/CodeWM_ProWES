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
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedRows = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    }
                }
                selectedRows.add(selectedRow);
            }
            rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows = rows.stream()
                .filter(row -> columnIndex >= 0 && columnIndex < row.size() && value.equals(row.get(columnIndex)))
                .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows = rows.stream()
                .filter(row -> columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                .toList();
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            rows.sort(new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    String cell1 = columnIndex >= 0 && columnIndex < row1.size() ? row1.get(columnIndex) : "";
                    String cell2 = columnIndex >= 0 && columnIndex < row2.size() ? row2.get(columnIndex) : "";
                    return cell1.compareTo(cell2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : rows) {
                try {
                    if (columnIndex >= 0 && columnIndex < row.size()) {
                        String cellValue = row.get(columnIndex);
                        if (!cellValue.isEmpty()) {
                            aggregateSum += Double.parseDouble(cellValue);
                        }
                    }
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            String exportCSV = exportCSV(rows);
            int filteredCount = rows.size();
            return new PipelineResult(filteredCount, sumConfigured ? aggregateSum : 0.0, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\\r?\\n");
            List<List<String>> result = new ArrayList<>();
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    String[] cells = line.split(",", -1);
                    List<String> row = List.of(cells);
                    result.add(row);
                }
            }
            if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
                result.remove(result.size() - 1);
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    sb.append(row.get(i));
                    if (i < row.size() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove trailing newline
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
}