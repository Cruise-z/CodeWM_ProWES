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

    public static Main.PipelineResult demoPipeline() {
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
        private final List<List<String>> rows;
        private final boolean[] selectedColumns;
        private Integer sumColumnIndex = null;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.selectedColumns = new boolean[rows.get(0).size()];
            Arrays.fill(this.selectedColumns, true);
        }

        public Pipeline selectColumns(int... indices) {
            Arrays.fill(this.selectedColumns, false);
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    this.selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= selectedColumns.length) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of range.");
            }
            for (int i = rows.size() - 1; i > 0; i--) { // Start from the end to avoid ConcurrentModificationException
                if (!value.equals(getSelectedCellValue(rows.get(i), columnIndex))) {
                    rows.remove(i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= selectedColumns.length) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of range.");
            }
            for (int i = rows.size() - 1; i > 0; i--) { // Start from the end to avoid ConcurrentModificationException
                if ("".equals(getSelectedCellValue(rows.get(i), columnIndex))) {
                    rows.remove(i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= selectedColumns.length) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of range.");
            }
            Collections.sort(rows.subList(1, rows.size()), new Comparator<List<String>>() {
                @Override
                public int compare(List<String> r1, List<String> r2) {
                    return getSelectedCellValue(r1, columnIndex).compareTo(getSelectedCellValue(r2, columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= selectedColumns.length) {
                throw new IndexOutOfBoundsException("Column index " + columnIndex + " is out of range.");
            }
            this.sumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : rows.subList(1, rows.size())) { // skip header
                try {
                    double value = Double.parseDouble(getSelectedCellValue(row, columnIndex));
                    this.aggregateSum += value;
                } catch (NumberFormatException ignored) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            if (sumColumnIndex != null) {
                sumColumn(sumColumnIndex);
            }
            return new PipelineResult(this.rows, this.aggregateSum);
        }

        private String getSelectedCellValue(List<String> row, int columnIndex) {
            return selectedColumns[columnIndex] ? row.get(columnIndex) : "";
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedRows = new ArrayList<>();
            String[] lines = csvText.trim().split("(?<=\\r|\\n)|\\r\\n");
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                parsedRows.add(Arrays.asList(cells));
            }
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size() - 1).size() == 1 && parsedRows.get(parsedRows.size() - 1).get(0).isEmpty()) {
                parsedRows.remove(parsedRows.size() - 1); // drop only trailing empty line(s)
            }
            return parsedRows;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvSnapshot;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.aggregateSum = aggregateSum;
            this.filteredCount = rows.size() - 1; // subtract header row
            this.csvSnapshot = exportCSV(rows);
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvSnapshot;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                for (int j = 0; j < sheet.get(i).size(); j++) {
                    sb.append(sheet.get(i).get(j));
                    if (j < sheet.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }
}