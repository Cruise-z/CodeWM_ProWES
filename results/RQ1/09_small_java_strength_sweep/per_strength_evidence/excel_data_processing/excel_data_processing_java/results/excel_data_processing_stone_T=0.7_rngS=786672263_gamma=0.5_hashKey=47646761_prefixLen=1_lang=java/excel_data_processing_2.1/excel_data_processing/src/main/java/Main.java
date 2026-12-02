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
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumnIndex = -1;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            this.sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of range");
            }
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.get(columnIndex).equals(value)) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of range");
            }
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of range");
            }
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    return o1.get(columnIndex).compareTo(o2.get(columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of range");
            }
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = 0.0;
            if (sumConfigured) {
                for (List<String> row : sheet) {
                    try {
                        double value = Double.parseDouble(row.get(sumColumnIndex));
                        aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return new PipelineResult(sheet, aggregateSum);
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

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csvText.split("\\r?\\n");
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            String[] cells = line.split(",", -1);
            sheet.add(Arrays.asList(cells));
        }
        return sheet;
    }
}