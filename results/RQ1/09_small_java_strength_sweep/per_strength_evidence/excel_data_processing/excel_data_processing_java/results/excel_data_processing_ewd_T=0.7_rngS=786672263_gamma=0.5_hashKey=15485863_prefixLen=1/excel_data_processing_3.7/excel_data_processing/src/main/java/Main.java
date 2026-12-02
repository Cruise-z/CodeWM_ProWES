import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsv = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsv)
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
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < 0 || index >= row.size()) {
                        throw new IndexOutOfBoundsException("Column index out of range");
                    }
                    newRow.add(row.get(index));
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = sheet.stream()
                    .filter(row -> value.equals(row.get(columnIndex)))
                    .toList();
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = sheet.stream()
                    .filter(row -> !row.get(columnIndex).isEmpty())
                    .toList();
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            for (List<String> row : sheet) {
                try {
                    aggregateSum += Double.parseDouble(row.get(columnIndex));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            String exportCsv = exportCSV(sheet);
            double calculatedSum = sumConfigured ? aggregateSum : 0.0;
            return new PipelineResult(filteredCount, calculatedSum, exportCsv);
        }

        private Sheet parseCSV(String csvText) {
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : csvText.split("(?:\\r?\\n)+")) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] cells = line.split(",", -1);
                parsedSheet.add(Arrays.asList(cells));
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            List<String> lines = new ArrayList<>();
            for (List<String> row : sheet) {
                lines.add(String.join(",", row));
            }
            return String.join("\n", lines);
        }

        interface Sheet {
            List<String> get(int i);

            int size();

            default Stream<List<String>> stream() {
                return ((List<List<String>>) this).stream();
            }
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
}