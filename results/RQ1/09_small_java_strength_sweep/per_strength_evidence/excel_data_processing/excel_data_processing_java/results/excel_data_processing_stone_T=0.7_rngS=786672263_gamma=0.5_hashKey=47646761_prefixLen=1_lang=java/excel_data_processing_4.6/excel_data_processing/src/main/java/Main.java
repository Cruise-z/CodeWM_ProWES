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
            for (int i = sheet.size() - 1; i >= 0; i--) {
                if (!value.equals(getOrDefault(sheet.get(i), columnIndex, ""))) {
                    sheet.remove((int) i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = sheet.size() - 1; i >= 0; i--) {
                if ("".equals(getOrDefault(sheet.get(i), columnIndex, ""))) {
                    sheet.remove((int) i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    return getOrDefault(o1, columnIndex, "").compareTo(getOrDefault(o2, columnIndex, ""));
                }
            });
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
                        double value = Double.parseDouble(row.get(aggregateSumColumnIndex));
                        aggregateSum += value;
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            return new PipelineResult(aggregateSum, sheet);
        }

        private static Sheet parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    String[] cells = line.split(",", -1);
                    List<String> row = Arrays.asList(cells);
                    sheet.add(row);
                }
            }
            return new Sheet(sheet.subList(1, sheet.size()), sheet.get(0)); // skip header
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private static String getOrDefault(List<String> row, int columnIndex, String defaultValue) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : defaultValue;
        }
    }

    public static class PipelineResult {
        private final double aggregateSum;
        private final String csvSnapshot;
        private final int filteredCount;

        public PipelineResult(double aggregateSum, List<List<String>> sheet) {
            this.aggregateSum = aggregateSum;
            this.csvSnapshot = exportCSV(sheet);
            this.filteredCount = sheet.size();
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

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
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