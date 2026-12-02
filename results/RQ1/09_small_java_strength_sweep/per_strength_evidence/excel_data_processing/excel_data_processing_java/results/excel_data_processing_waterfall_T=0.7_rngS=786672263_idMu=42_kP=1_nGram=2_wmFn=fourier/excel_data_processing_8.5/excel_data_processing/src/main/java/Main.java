import java.util.*;
import java.util.stream.Collectors;

class Main {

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
        
        return new Pipeline(demoCsvFixture)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2)
            .run();
    }

    static class Pipeline {
        private List<List<String>> data;
        private int? aggregateColumn = null;

        public Pipeline(String csvText) {
            data = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            data = data.stream()
                       .map(row -> {
                           List<String> newRow = new ArrayList<>();
                           for (int index : indices) {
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
            data = data.stream()
                       .filter(row -> columnIndex >= 0 && columnIndex < row.size() &&
                                       value.equals(row.get(columnIndex)))
                       .collect(Collectors.toList());
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            data = data.stream()
                       .filter(row -> columnIndex >= 0 && columnIndex < row.size() &&
                                       !row.get(columnIndex).isEmpty())
                       .collect(Collectors.toList());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            data = data.stream()
                       .sorted((r1, r2) -> {
                           String v1 = columnIndex >= 0 && columnIndex < r1.size() ? r1.get(columnIndex) : "";
                           String v2 = columnIndex >= 0 && columnIndex < r2.size() ? r2.get(columnIndex) : "";
                           return v1.compareTo(v2);
                       })
                       .collect(Collectors.toList());
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = data.size();
            double aggregateSum = 0.0;
            if (aggregateColumn != null) {
                for (List<String> row : data) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(aggregateColumn));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            String exportCSV = exportCSV(data);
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
        List<List<String>> data = new ArrayList<>();
        String[] lines = csv.split("(?:\r\n|\r|\n)");
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            data.add(Arrays.asList(cells));
        }
        // Drop only trailing empty line(s)
        if (!data.isEmpty() && data.get(data.size() - 1).isEmpty()) {
            data.remove(data.size() - 1);
        }
        return data;
    }

    private static String exportCSV(List<List<String>> data) {
        return data.stream()
                   .map(row -> row.stream().collect(Collectors.joining(",")))
                   .collect(Collectors.joining("\n"));
    }
}