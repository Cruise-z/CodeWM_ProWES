import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // Entry point; runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // Builds and runs the demo pipeline on a fixed CSV fixture; returns a deterministic PipelineResult.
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

    public static class Pipeline {
        private List<List<String>> data;
        private int? aggregateColumn = null;

        public Pipeline(String csvText) {
            this.data = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            if (indices.length > 0) {
                this.data = this.data.stream()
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
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex >= 0 && columnIndex < this.data.get(0).size()) {
                this.data = this.data.stream()
                    .filter(row -> value.equals(row.get(columnIndex)))
                    .collect(Collectors.toList());
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < this.data.get(0).size()) {
                this.data = this.data.stream()
                    .filter(row -> !row.get(columnIndex).isEmpty())
                    .collect(Collectors.toList());
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < this.data.get(0).size()) {
                this.data.sort(Comparator.comparing(row -> row.get(columnIndex)));
            }
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < this.data.get(0).size()) {
                this.aggregateColumn = columnIndex;
            }
            return this;
        }

        public PipelineResult run() {
            int filteredCount = this.data.size();
            double aggregateSum = 0.0;
            if (this.aggregateColumn != null) {
                aggregateSum = sumColumn(this.data, this.aggregateColumn);
            }
            String exportCSV = exportCSV(this.data);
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
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] cells = line.split(",", -1);
                data.add(Arrays.asList(cells));
            }
        }
        return data;
    }

    private static String exportCSV(List<List<String>> data) {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : data) {
            for (int i = 0; i < row.size(); i++) {
                sb.append(row.get(i));
                if (i < row.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("\n");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1); // Remove last newline
        }
        return sb.toString();
    }

    private static double sumColumn(List<List<String>> data, int col) {
        double sum = 0.0;
        for (List<String> row : data) {
            try {
                sum += Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }
}