import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String demoCsvFixture = 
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
        return new Pipeline(demoCsvFixture)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2)
            .run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumn;
        private double sum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumn = -1;
            this.sum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                newSheet.add(newRow);
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(getCellSafe(row, columnIndex))) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!"".equals(getCellSafe(row, columnIndex))) {
                    newSheet.add(row);
                }
            }
            this.sheet = newSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing((List<String> row) -> getCellSafe(row, columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumn = columnIndex;
            this.sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(getCellSafe(row, columnIndex));
                    this.sum += value;
                } catch (NumberFormatException ignored) {
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, sumConfigured ? sum : 0.0);
        }

        private String getCellSafe(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rowsSnapshot;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double sum) {
            this.rowsSnapshot = new ArrayList<>(rows);
            this.aggregateSum = sum;
        }

        public int getFilteredCount() {
            return rowsSnapshot.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : rowsSnapshot) {
                for (int i = 0; i < row.size(); i++) {
                    if (i > 0) {
                        sb.append(",");
                    }
                    sb.append(row.get(i));
                }
                sb.append("\n");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // Remove the last newline
            }
            return sb.toString();
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty() || !lines[lines.length - 1].equals(line)) {
                String[] cells = line.split(",", -1);
                for (int i = 0; i < cells.length; i++) {
                    cells[i] = cells[i].trim(); // Trim each cell
                }
                sheet.add(Arrays.asList(cells));
            }
        }
        return sheet;
    }
}