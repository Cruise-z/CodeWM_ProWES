import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE =
            "\"region,product,qty,price\"\n" +
            "\"US,Widget,3,9.99\"\n" +
            "\"EU,Widget,2,8.50\"\n" +
            "\"US,Gadget,,12.00\"\n" +
            "\"US,Widget,foo,7.25\"\n" +
            "\"APAC,Widget,5,8.00\"\n" +
            "\"US,Widget,1,\"";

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
        private final List<List<String>> sheet;
        private int? aggregateSumColumnIndex = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < sheet.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < sheet.get(i).size()) {
                        newRow.add(sheet.get(i).get(index));
                    }
                }
                sheet.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> !value.equals(row.getOrDefault(columnIndex, "").trim()));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> "".equals(row.getOrDefault(columnIndex, "").trim()));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new ColumnComparator(columnIndex));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            double aggregateSum = 0.0;
            if (aggregateSumColumnIndex != null) {
                for (List<String> row : sheet) {
                    try {
                        double cellValue = Double.parseDouble(row.get(aggregateSumColumnIndex).trim());
                        aggregateSum += cellValue;
                    } catch (NumberFormatException ignored) {}
                }
            }
            return new PipelineResult(sheet, aggregateSum);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.trim().split("(\\r\\n|\\n)+");
            for (String line : lines) {
                sheet.add(new ArrayList<>(Arrays.asList(line.split(",", -1))));
            }
            // Remove trailing empty line if any
            if (!sheet.isEmpty() && sheet.get(sheet.size() - 1).stream().allMatch(String::isEmpty)) {
                sheet.remove(sheet.size() - 1);
            }
            return sheet;
        }

        private static class ColumnComparator implements Comparator<List<String>> {
            private final int columnIndex;

            public ColumnComparator(int columnIndex) {
                this.columnIndex = columnIndex;
            }

            @Override
            public int compare(List<String> r1, List<String> r2) {
                return r1.getOrDefault(columnIndex, "").compareTo(r2.getOrDefault(columnIndex, ""));
            }
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.aggregateSum = aggregateSum;
            this.filteredCount = rows.size();
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                for (int j = 0; j < rows.get(i).size(); j++) {
                    sb.append(rows.get(i).get(j));
                    if (j < rows.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }
}