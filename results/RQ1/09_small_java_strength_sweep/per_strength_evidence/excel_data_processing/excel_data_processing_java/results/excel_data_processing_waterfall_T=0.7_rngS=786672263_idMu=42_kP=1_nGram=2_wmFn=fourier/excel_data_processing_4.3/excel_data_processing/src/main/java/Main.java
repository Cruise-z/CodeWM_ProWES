import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // Entry point; runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // Builds and runs the demo pipeline on a fixed CSV fixture.
        String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

        Pipeline pipeline = new Pipeline(demoCsvFixture)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);

        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private int? aggregateColumn = null;

        public Pipeline(String csvText) {
            // Constructs a pipeline from CSV text.
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            // Select columns in the given order (0-based).
            this.sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            // Keeps rows whose cell at columnIndex equals value (exact String match).
            this.sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            // Keeps rows whose cell at columnIndex is not the empty string.
            this.sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            // Stable ascending lexicographic sort by the given column.
            this.sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            // Configures a numeric sum over the given column.
            this.aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // Executes the configured pipeline and returns a PipelineResult.
            int filteredCount = sheet.size();
            double aggregateSum = this.aggregateColumn != null ? sumColumn(sheet, this.aggregateColumn) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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
            // Returns the number of rows after filtering.
            return filteredCount;
        }

        public double getAggregateSum() {
            // Returns the computed sum.
            return aggregateSum;
        }

        public String getExportCSV() {
            // Returns the deterministic CSV snapshot.
            return exportCSV;
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        // Parses CSV text into a List of rows (each row is a List of Strings).
        return Arrays.stream(csv.split("\r?\n"))
                     .map(row -> Arrays.asList(row.split(",", -1)))
                     .collect(Collectors.toList());
    }

    private static String exportCSV(List<List<String>> sheet) {
        // Exports a List of rows (each row is a List of Strings) into CSV text.
        return sheet.stream()
                   .map(row -> String.join(",", row))
                   .collect(Collectors.joining("\n"));
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        // Selects specific columns from the sheet.
        return sheet.stream()
                   .map(row -> {
                       List<String> selectedRow = new ArrayList<>();
                       for (int index : indices) {
                           if (index >= 0 && index < row.size()) {
                               selectedRow.add(row.get(index));
                           } else {
                               selectedRow.add("");
                           }
                       }
                       return selectedRow;
                   })
                   .collect(Collectors.toList());
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        // Filters rows where the specified column equals the given value.
        return sheet.stream()
                   .filter(row -> row.get(col).equals(value))
                   .collect(Collectors.toList());
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        // Filters rows where the specified column is not empty.
        return sheet.stream()
                   .filter(row -> !row.get(col).isEmpty())
                   .collect(Collectors.toList());
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        // Sorts the sheet by the specified column.
        return sheet.stream()
                   .sorted(Comparator.comparing(row -> row.get(col)))
                   .collect(Collectors.toList());
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        // Sums the numeric values in the specified column, ignoring non-parseable values.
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