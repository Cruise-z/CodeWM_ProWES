import java.util.*;
import java.util.stream.Collectors;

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
        // Runs the demo pipeline and ensures everything works deterministically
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

    static class Pipeline {
        private List<List<String>> sheet;
        private int? aggregateColumn = null;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<Integer> indexList = Arrays.asList(indices);
            this.sheet = this.sheet.stream()
                                  .map(row -> {
                                      List<String> newRow = new ArrayList<>();
                                      for (int index : indexList) {
                                          if (index >= 0 && index < row.size()) {
                                              newRow.add(row.get(index));
                                          }
                                      }
                                      return newRow;
                                  })
                                  .collect(Collectors.toList());
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = this.sheet.stream()
                                  .filter(row -> value.equals(row.get(columnIndex)))
                                  .collect(Collectors.toList());
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = this.sheet.stream()
                                  .filter(row -> !row.get(columnIndex).isEmpty())
                                  .collect(Collectors.toList());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet.sort(Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (this.aggregateColumn != null) {
                this.aggregateSum = sumColumn(this.sheet, this.aggregateColumn);
            }
            return new PipelineResult(this.sheet, this.aggregateSum);
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size();
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> result = new ArrayList<>();
        String[] lines = csv.split("(?:\r\n|\r|\n)");
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            result.add(Arrays.asList(cells));
        }
        if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
            result.remove(result.size() - 1);
        }
        return result;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                sb.append(row.get(i));
                if (i < row.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("\n");
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n') {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                sum += Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }
}