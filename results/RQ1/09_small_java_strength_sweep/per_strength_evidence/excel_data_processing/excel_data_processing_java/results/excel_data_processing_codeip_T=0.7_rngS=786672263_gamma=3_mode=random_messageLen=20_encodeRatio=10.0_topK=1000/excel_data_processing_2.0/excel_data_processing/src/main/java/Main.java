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
            if (columnIndex < 0 || columnIndex >= rows.get(0).size()) throw new IndexOutOfBoundsException();
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= rows.get(0).size()) throw new IndexOutOfBoundsException();
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : rows) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= rows.get(0).size()) throw new IndexOutOfBoundsException();
            rows.sort(Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= rows.get(0).size()) throw new IndexOutOfBoundsException();
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double sum = 0.0;
            if (sumColumnIndex != null) {
                for (List<String> row : rows) {
                    try {
                        double value = Double.parseDouble(row.get(sumColumnIndex));
                        sum += value;
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            String exportCSV = exportCSV(this.rows);
            return new PipelineResult(rows.size(), sum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\r?\n");
            if (lines[lines.length - 1].isEmpty()) {
                lines = Arrays.copyOfRange(lines, 0, lines.length - 1);
            }
            List<List<String>> parsedRows = new ArrayList<>();
            for (String line : lines) {
                parsedRows.add(Arrays.asList(line.split(",", -1)));
            }
            return parsedRows;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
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
}