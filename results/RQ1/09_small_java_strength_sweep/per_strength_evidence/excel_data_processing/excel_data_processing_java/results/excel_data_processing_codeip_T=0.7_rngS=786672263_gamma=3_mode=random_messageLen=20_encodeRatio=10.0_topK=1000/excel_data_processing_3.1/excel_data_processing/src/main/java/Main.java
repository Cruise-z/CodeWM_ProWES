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
        // A01
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // A02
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
        private Integer sumColumnIndex = null;

        public Pipeline(String csvText) {
            // A03
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            // A04
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            // A05
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            // A06
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            // A07
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            // A08
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // A09
            return new PipelineResult(sheet, sumColumnIndex);
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                result.add(newRow);
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > col && row.get(col).equals(value)) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > col && !row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            sheet.sort(new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    if (o1.size() > col && o2.size() > col) {
                        return o1.get(col).compareTo(o2.get(col));
                    }
                    return 0;
                }
            });
            return sheet;
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\r?\n");
            List<List<String>> sheet = new ArrayList<>();
            for (String line : lines) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
            // Drop only trailing empty lines
            if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).stream().allMatch(String::isEmpty)) {
                sheet.remove(sheet.size() - 1);
            }
            return sheet;
        }
    }

    public static class PipelineResult {

        private final List<List<String>> rows;
        private final double aggregateSum;
        private final int filteredCount;

        public PipelineResult(List<List<String>> rows, Integer sumColumnIndex) {
            this.rows = rows;
            this.filteredCount = rows.size();
            if (sumColumnIndex != null) {
                this.aggregateSum = sumColumn(rows, sumColumnIndex);
            } else {
                this.aggregateSum = 0.0;
            }
        }

        public int getFilteredCount() {
            // A10
            return filteredCount;
        }

        public double getAggregateSum() {
            // A11
            return aggregateSum;
        }

        public String getExportCSV() {
            // A12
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

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException ignored) {
                    // skip non-parseable values
                }
            }
            return sum;
        }
    }
}