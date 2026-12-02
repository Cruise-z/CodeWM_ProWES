import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE = 
        "region,product,qty,price\n" +
        "US,Widget,3,9.99\n" +
        "EU,Widget,2,8.50\n" +
        "US,Gadget,,12.00\n" +
        "US,Widget,foo,7.25\n" +
        "APAC,Widget,5,8.00\n" +
        "US,Widget,1,";

    public static void main(String[] args) {
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(DEMO_CSV_FIXTURE);
        pipeline.selectColumns(0, 1, 2)
              .filterEquals(0, "US")
              .filterEquals(1, "Widget")
              .filterNonEmpty(2)
              .sortBy(2)
              .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumn;
        private int filteredCount;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            if (sheet.isEmpty()) {
                return this;
            }
            List<List<String>> selectedColumnsSheet = new ArrayList<>();
            selectedColumnsSheet.add(selectCells(sheet.get(0), indices));
            for (int i = 1; i < sheet.size(); i++) {
                List<String> row = selectCells(sheet.get(i), indices);
                selectedColumnsSheet.add(row);
            }
            this.sheet = selectedColumnsSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException();
            }
            List<List<String>> filteredSheet = new ArrayList<>();
            filteredSheet.add(sheet.get(0));
            for (int i = 1; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                if (row.get(columnIndex).equals(value)) {
                    filteredSheet.add(row);
                }
            }
            this.filteredCount = filteredSheet.size() - 1;
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException();
            }
            List<List<String>> filteredSheet = new ArrayList<>();
            filteredSheet.add(sheet.get(0));
            for (int i = 1; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                if (!row.get(columnIndex).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            this.filteredCount = filteredSheet.size() - 1;
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException();
            }
            Comparator<List<String>> comparator = Comparator.comparing(row -> row.get(columnIndex));
            Collections.sort(sheet.subList(1, sheet.size()), comparator);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException();
            }
            sumConfigured = true;
            sumColumn = columnIndex;
            aggregateSum = 0.0;
            for (int i = 1; i < sheet.size(); i++) {
                try {
                    double value = Double.parseDouble(sheet.get(i).get(columnIndex));
                    aggregateSum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public Main.PipelineResult run() {
            if (sumConfigured) {
                aggregateSum(sumColumn);
            }
            String resultCSV = exportCSV(sheet);
            return new Main.PipelineResult(filteredCount, aggregateSum, resultCSV);
        }

        private List<String> selectCells(List<String> row, int[] indices) {
            List<String> selectedCells = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < row.size()) {
                    selectedCells.add(row.get(index));
                }
            }
            return selectedCells;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    if (j > 0) {
                        sb.append(',');
                    }
                    sb.append(row.get(j));
                }
                if (i != sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\\r?\\n");
            List<List<String>> sheet = new ArrayList<>();
            for (String line : lines) {
                List<String> cells = List.of(line.split("(,)", -1)); // Preserve empty cells
                sheet.add(cells);
            }
            // Drop trailing empty lines if any
            while (!sheet.isEmpty() && sheet.get(sheet.size() - 1).size() == 1 && sheet.get(sheet.size() - 1).get(0).isEmpty()) {
                sheet.remove(sheet.size() - 1);
            }
            return sheet;
        }

    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String resultCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String resultCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.resultCSV = resultCSV;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return resultCSV;
        }

    }
}