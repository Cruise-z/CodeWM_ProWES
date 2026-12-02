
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
        private int? sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            sumColumnIndex = null;
            aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            for (int index : indices) {
                sheet = selectColumns(sheet, index);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumColumnIndex != null) {
                aggregateSum = sumColumn(sheet, sumColumnIndex);
            }
            String export = exportCSV(sheet);
            return new PipelineResult(sheet.size(), aggregateSum, export);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csvText.split("(\r\n|\r|\n)")) {
                // ignore trailing empty lines
                if (line.trim().isEmpty() && sheet.isEmpty()) {
                    continue;
                }
                result.add(Arrays.asList(line.split(",", -1))); // preserve empty cells
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    sb.append(row.get(i));
                    if (i < row.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append('\n');
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1); // remove trailing newline
            }
            return sb.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int index) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (index >= 0 && index < row.size()) {
                    // ensure that out-of-bound indices do not cause errors before use
                    result.add(Arrays.asList(row.get(index)));
                }
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                // ensure that out-of-bound indices do not cause errors before use
                if (col >= 0 && col < row.size() && row.get(col).equals(value)) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                // ensure that out-of-bound indices do not cause errors before use
                if (col >= 0 && col < row.size() && !row.get(col).equals("")) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> a, List<String> b) {
                    // ensure that out-of-bound indices do not cause errors before use
                    String aVal = col >= 0 && col < a.size() ? a.get(col) : "";
                    String bVal = col >= 0 && col < b.size() ? b.get(col) : "";
                    return aVal.compareTo(bVal);
                }
            });
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                // ensure that out-of-bound indices do not cause errors before use
                if (col >= 0 && col < row.size()) {
                    String val = row.get(col);
                    try {
                        sum += Double.parseDouble(val);
                    } catch (NumberFormatException e) {
                        // ignore non-parseable values
                    }
                }
            }
            return sum;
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