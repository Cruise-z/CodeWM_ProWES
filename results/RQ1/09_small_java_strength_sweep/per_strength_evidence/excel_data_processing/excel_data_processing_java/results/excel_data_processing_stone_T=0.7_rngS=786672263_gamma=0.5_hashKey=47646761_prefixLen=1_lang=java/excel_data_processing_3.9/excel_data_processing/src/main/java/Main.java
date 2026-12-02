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
        private List<List<String>> sheet;
        private int? aggregateCol = null;
        private boolean sumConfigured = false;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < this.sheet.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < this.sheet.get(i).size()) {
                        newRow.add(this.sheet.get(i).get(index));
                    } else {
                        newRow.add("");
                    }
                }
                this.sheet.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet.removeIf(row -> !value.equals(getOrDefault(row, columnIndex)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet.removeIf(row -> "".equals(getOrDefault(row, columnIndex)));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(this.sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> r1, List<String> r2) {
                    return getOrDefault(r1, columnIndex).compareTo(getOrDefault(r2, columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            this.sumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = this.sheet.size();
            double aggregateSum = sumColumn(this.sheet, aggregateCol, sumConfigured);
            String csvOutput = exportCSV(this.sheet);
            return new PipelineResult(filteredCount, aggregateSum, csvOutput);
        }

        private String getOrDefault(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }

        private double sumColumn(List<List<String>> sheet, Integer columnIndex, boolean sumConfigured) {
            if (!sumConfigured || columnIndex == null) {
                return 0.0;
            }
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    String value = row.getOrDefault(columnIndex, "0");
                    sum += Double.parseDouble(value);
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvOutput;

        public PipelineResult(int filteredCount, double aggregateSum, String csvOutput) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvOutput = csvOutput;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvOutput;
        }
    }

    private static Sheet parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            sheet.add(Arrays.asList(line.split(",")));
        }
        return new Sheet(sheet);
    }

    private static String exportCSV(Sheet sheet) {
        List<List<String>> data = sheet.getData();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).size(); j++) {
                sb.append(data.get(i).get(j));
                if (j < data.get(i).size() - 1) {
                    sb.append(",");
                }
            }
            if (i < data.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private static class Sheet {
        private final List<List<String>> data;

        public Sheet(List<List<String>> data) {
            this.data = data;
        }

        public List<List<String>> getData() {
            return data;
        }
    }
}