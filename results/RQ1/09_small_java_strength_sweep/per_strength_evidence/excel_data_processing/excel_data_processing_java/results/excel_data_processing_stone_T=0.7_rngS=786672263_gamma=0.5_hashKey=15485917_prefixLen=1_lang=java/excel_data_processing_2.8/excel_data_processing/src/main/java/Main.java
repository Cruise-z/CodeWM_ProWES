import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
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
        private Integer sumColumnIndex = null;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedColumns.add(selectedRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds");
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds");
            }
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex < 0 || columnIndex >= sheet.get(0).size()) {
                throw new IndexOutOfBoundsException("Column index out of bounds");
            }
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumColumnIndex != null) {
                this.aggregateSum = sumColumn(sumColumnIndex);
            }
            return new PipelineResult(sheet, this.aggregateSum);
        }

        private double sumColumn(int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(columnIndex));
                    sum += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, double aggregateSum) {
            this.rows = rows;
            this.filteredCount = rows.size();
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    csvBuilder.append(row.get(j));
                    if (j < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (i < rows.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }

    private static List<List<String>> parseCSV(String csvText) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csvText.trim().split("\n");
        for (String line : lines) {
            String[] cells = line.split(",", -1);
            for (int i = 0; i < cells.length; i++) {
                cells[i] = cells[i].trim();
            }
            if (!line.isEmpty() || lines[lines.length - 1] != line) {
                sheet.add(List.of(cells));
            }
        }
        return sheet;
    }
}