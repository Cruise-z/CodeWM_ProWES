import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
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

    static class Pipeline {
        private List<List<String>> sheet;
        private int aggregateColIndex = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterRows(sheet, columnIndex, cell -> cell.equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterRows(sheet, columnIndex, cell -> !cell.isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> 
                row.get(columnIndex).isEmpty() ? "" : row.get(columnIndex)
            ));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = aggregateColIndex != -1 ? sumColumn(sheet, aggregateColIndex) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csv) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csv.split("\\r?\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty() || sheet.isEmpty()) {
                    sheet.add(Arrays.asList(line.split(",")));
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row)).append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove the last newline
            }
            return csvBuilder.toString();
        }

        private List<List<String>> filterRows(List<List<String>> sheet, int columnIndex, java.util.function.Predicate<String> predicate) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (predicate.test(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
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
}