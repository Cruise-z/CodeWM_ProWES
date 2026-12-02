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

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = aggregateColumn != null ? sumColumn(sheet, aggregateColumn) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }
    }

    static class PipelineResult {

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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> result = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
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
        return sheet.stream()
                   .map(row -> row.stream().collect(Collectors.joining(",")))
                   .collect(Collectors.joining("\n"));
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        List<Integer> validIndices = Arrays.stream(indices)
                                           .filter(i -> i >= 0 && i < sheet.get(0).size())
                                           .boxed()
                                           .collect(Collectors.toList());
        return sheet.stream()
                   .map(row -> validIndices.stream()
                                           .map(row::get)
                                           .collect(Collectors.toList()))
                   .collect(Collectors.toList());
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        return sheet.stream()
                   .filter(row -> value.equals(row.get(col)))
                   .collect(Collectors.toList());
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        return sheet.stream()
                   .filter(row -> !row.get(col).isEmpty())
                   .collect(Collectors.toList());
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        return sheet.stream()
                   .sorted(Comparator.comparing(row -> row.get(col)))
                   .collect(Collectors.toList());
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        return sheet.stream()
                   .map(row -> row.get(col))
                   .filter(cell -> !cell.isEmpty())
                   .mapToDouble(cell -> {
                       try {
                           return Double.parseDouble(cell);
                       } catch (NumberFormatException e) {
                           return 0.0;
                       }
                   })
                   .sum();
    }
}