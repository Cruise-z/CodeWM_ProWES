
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
                if (!(row.get(columnIndex) == null || "".equals(row.get(columnIndex)))) {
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
            aggregateSum = sumColumn(this.rows, columnIndex);
            return this;
        }

        PipelineResult run() {
            if (sumConfigured && rows.stream().noneMatch(row -> isValidDouble(row.get(0)))) {
                aggregateSum = 0.0;
            }
            return new PipelineResult(this.rows, aggregateSum);
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    String cell = row.get(col).trim();
                    if (!cell.isEmpty()) {
                        double value = Double.parseDouble(cell);
                        sum += value;
                    }
                } catch (NumberFormatException ignore) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }

        private static boolean isValidDouble(String s) {
            try {
                Double.parseDouble(s);
                return true;
            } catch (NumberFormatException ignored) {
                return false;
            }
        }

        private static List<List<String>> parseCSV(String csvText) {
            if (csvText == null) return new ArrayList<>();
            String[] lines = csvText.trim().split("(\\r\\n|\\n|\\r)");
            if (lines.length <= 1) return new ArrayList<>();

            List<List<String>> rows = new ArrayList<>();
            for (int i = 1; i < lines.length; i++) {  // skip headers
                String line = lines[i];
                if (line.trim().isEmpty()) continue;  // drop only trailing empty line(s)
                String[] parts = line.split(",", -1);  // preserves empty cells between commas, empty strings for missing cells
                Arrays.asList(parts).replaceAll(p -> p.trim());
                rows.add(new ArrayList<>(Arrays.asList(parts)));
            }
            return rows;
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvExport;
    
        PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.aggregateSum = aggregateSum;
            if (rows == null) {
                this.csvExport = "";
                this.filteredCount = 0;
            } else {
                this.csvExport = exportCSV(rows);
                this.filteredCount = rows.size();
            }
        }
    
        int getFilteredCount() {
            return filteredCount;
        }
    
        double getAggregateSum() {
            return aggregateSum;
        }
    
        String getExportCSV() {
            return csvExport;
        }
    
        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); ++i) {
                for (int j = 0; j < sheet.get(i).size(); ++j) {
                    sb.append(sheet.get(i).get(j));
                    if (j < sheet.get(i).size() - 1) sb.append(',');
                }
                if (i < sheet.size() - 1) sb.append('\n');
            }
            return sb.toString();
        }
    }
}