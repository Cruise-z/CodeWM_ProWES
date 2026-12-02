
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_Fixture = 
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
        return new Pipeline(DEMO_CSV_Fixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private double aggregateSum = 0.0;

        Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        Pipeline selectColumns(int... indices) {
            if (this.rows.isEmpty()) return this;
            List<List<String>> selected = new ArrayList<>();
            for (List<String> row : rows) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                selected.add(newRow);
            }
            this.rows = selected;
            return this;
        }

        Pipeline filterEquals(int columnIndex, String value) {
            if (this.rows.isEmpty()) return this;
            if (columnIndex < 0 || columnIndex > rows.get(0).size()) throw new IndexOutOfBoundsException();
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : rows) {
                if ((row.get(columnIndex) != null && row.get(columnIndex).equals(value))
                    || (row.get(columnIndex) == null && value == null)) {
                    filtered.add(row);
                }
            }
            this.rows = filtered;
            return this;
        }

        Pipeline filterNonEmpty(int columnIndex) {
            if (this.rows.isEmpty()) return this;
            if (columnIndex < 0 || columnIndex > rows.get(0).size()) throw new IndexOutOfBoundsException();
            List<List<String>> filtered = new ArrayList<>();
            for (List<String> row : rows) {
                if (!(row.get(columnIndex) != null && row.get(columnIndex).isEmpty())) {
                    filtered.add(row);
                }
            }
            this.rows = filtered;
            return this;
        }

        Pipeline sortBy(int columnIndex) {
            if (this.rows.isEmpty()) return this;
            if (columnIndex < 0 || columnIndex > rows.get(0).size()) throw new IndexOutOfBoundsException();
            Collections.sort(rows, new Comparator<List<String>>() {
                public int compare(List<String> r1, List<String> r2) {
                    String cell1 = r1.get(columnIndex);
                    String cell2 = r2.get(columnIndex);
                    if (cell1 == null) cell1 = "";
                    if (cell2 == null) cell2 = "";
                    return cell1.compareTo(cell2);
                }
            });
            return this;
        }

        Pipeline aggregateSum(int columnIndex) {
            if (this.rows.isEmpty()) return this;
            if (columnIndex < 0 || columnIndex > rows.get(0).size()) throw new IndexOutOfBoundsException();
            sumConfigured = true;
            aggregateSum = 0.0;
            for (List<String> row : rows) {
                try {
                    aggregateSum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException ignored) {}
            }
            return this;
        }

        PipelineResult run() {
            int filteredCount = rows.size();
            double sumResult = sumConfigured ? aggregateSum : 0.0;
            String csvExport = exportCSV(rows);
            return new PipelineResult(filteredCount, sumResult, csvExport);
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvExport;

        PipelineResult(int filteredCount, double aggregateSum, String csvExport) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvExport = csvExport;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }

    private static Sheet parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        for (String line : csvText.trim().split("\r?\n")) {
            if (line != null && !line.isEmpty()) {
                rows.add(new ArrayList<>(Arrays.asList(line.split(",", -1))));
            }
        }
        return new Sheet(rows);
    }

    private static class Sheet {
        private final List<List<String>> rows;

        private Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        private List<List<String>> getRows() {
            return new ArrayList<>(rows);
        }
    }

    private static String exportCSV(List<List<String>> sheetRows) {
        List<String> csvLines = new ArrayList<>();
        for (List<String> row : sheetRows) {
            StringBuilder lineBuilder = new StringBuilder();
            for (int i = 0; i < row.size(); ++i) {
                lineBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    lineBuilder.append(',');
                }
            }
            csvLines.add(lineBuilder.toString());
        }
        return String.join("\n", csvLines);
    }
}