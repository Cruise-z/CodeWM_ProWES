import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.DoublePredicate;

## src/main/java/Main.java
class Main {
    private final String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    private List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\r?\n");
        for (String line : lines) {
            if (!line.trim().isEmpty() || sheet.isEmpty()) {
                String[] cells = line.split(",", -1);
                sheet.add(Arrays.asList(cells));
            }
        }
        return sheet;
    }

    private String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        boolean first = true;
        for (List<String> row : sheet) {
            if (!first) csvBuilder.append('\n');
            first = false;
            for (int i = 0; i < row.size(); i++) {
                if (i != 0) csvBuilder.append(',');
                csvBuilder.append(row.get(i));
            }
        }
        return csvBuilder.toString();
    }

    private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            List<String> selectedRow = new ArrayList<>();
            for (int index : indices) {
                if (index < row.size()) {
                    selectedRow.add(row.get(index));
                }
            }
            result.add(selectedRow);
        }
        return result;
    }

    private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            if (columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                result.add(row);
            }
        }
        return result;
    }

    private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
        List<List<String>> result = new ArrayList<>();
        for (List<String> row : sheet) {
            if (columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
                result.add(row);
            }
        }
        return result;
    }

    private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
        List<List<String>> result = new ArrayList<>(sheet);
        Comparator<List<String>> comparator = Comparator.comparing(list -> 
            columnIndex < list.size() ? list.get(columnIndex) : ""
        );
        result.sort(comparator);
        return result;
    }

    private double sumColumn(List<List<String>> sheet, int columnIndex) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            if (columnIndex < row.size()) {
                String cell = row.get(columnIndex).strip();
                try {
                    double value = Double.parseDouble(cell);
                    sum += value;
                } catch (NumberFormatException ignored) {}
            }
        }
        return sum;
    }

    public static PipelineResult demoPipeline() {
        Main instance = new Main();
        return instance.pipelineRunner();
    }

    private PipelineResult pipelineRunner() {
        List<List<String>> sheet = parseCSV(demoCsvFixture);
        PipelineResult result = new Pipeline(demoCsvFixture)
                                .selectColumns(0, 1, 2)
                                .filterEquals(0, "US")
                                .filterEquals(1, "Widget")
                                .filterNonEmpty(2)
                                .sortBy(2)
                                .aggregateSum(2)
                                .run();
        return result;
    }

    public static void main(String[] args) {
        pipelineRunner();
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

        public int getFilteredCount() { return filteredCount; }

        public double getAggregateSum() { return aggregateSum; }

        public String getExportCSV() { return exportCSV; }
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private Integer aggregateColIdx = null;

        public Pipeline(String csv) { this.sheet = new Main().parseCSV(csv); }

        public Pipeline selectColumns(int... indices) {
            this.sheet = new Main().selectColumns(this.sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = new Main().filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = new Main().filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = new Main().sortBy(this.sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColIdx = columnIndex;
            return this;
        }

        public PipelineResult run() {
            String exportCSV = new Main().exportCSV(this.sheet);
            int filteredCount = sheet.size();
            double sum = aggregateColIdx != null ?
                        new Main().sumColumn(this.sheet, aggregateColIdx) :
                        0.0;
            return new PipelineResult(filteredCount, sum, exportCSV);
        }
    }
}