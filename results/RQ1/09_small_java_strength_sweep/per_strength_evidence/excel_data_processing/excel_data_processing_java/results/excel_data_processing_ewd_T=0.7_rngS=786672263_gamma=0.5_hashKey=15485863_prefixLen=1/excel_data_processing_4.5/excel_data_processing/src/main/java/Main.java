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

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final List<String> exportCsv;

        private PipelineResult(int filteredCount, double aggregateSum, List<String> exportCsv) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCsv = exportCsv;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return String.join("\n", exportCsv);
        }
    }

    public static class Pipeline {
        private List<String> headers;
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        private Pipeline(String csvText) {
            List<String> lines = Arrays.asList(csvText.split("\r?\n"));
            headers = splitRow(lines.get(0));
            rows = lines.stream()
                       .skip(1)
                       .map(Main::splitRow)
                       .toArray(List[]::new);
        }

        private Pipeline selectColumns(int... indices) {
            List<String> newHeaders = new ArrayList<>();
            List<List<String>> newRows = new ArrayList<>();
            
            for (int index : indices) {
                if (index < 0 || index >= headers.size()) {
                    continue;
                }
                newHeaders.add(headers.get(index));
            }
            
            for (List<String> row : rows) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < 0 || index >= row.size()) {
                        newRow.add("");
                    } else {
                        newRow.add(row.get(index));
                    }
                }
                newRows.add(newRow);
            }
            
            headers = newHeaders;
            rows = newRows;
            return this;
        }

        private Pipeline filterEquals(int columnIndex, String value) {
            rows.removeIf(row -> !getValueOrDefault(row, columnIndex).equals(value));
            return this;
        }

        private Pipeline filterNonEmpty(int columnIndex) {
            rows.removeIf(row -> "".equals(getValueOrDefault(row, columnIndex)));
            return this;
        }

        private Pipeline sortBy(int columnIndex) {
            Comparator<List<String>> comparator = (r1, r2) -> getValueOrDefault(r1, columnIndex).compareTo(getValueOrDefault(r2, columnIndex));
            Collections.sort(rows, comparator);
            return this;
        }

        private Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        private PipelineResult run() {
            int filteredCount = rows.size();
            double aggregateSum = sumConfigured ? calculateSum() : 0.0;
            List<String> exportCsv = createCsv();
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private double calculateSum() {
            double sum = 0.0;
            for (List<String> row : rows) {
                String value = row.get(sumColumnIndex);
                try {
                    sum += Double.parseDouble(value);
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }

        private List<String> createCsv() {
            List<String> csv = new ArrayList<>();
            csv.add(String.join(",", headers));
            for (List<String> row : rows) {
                csv.add(String.join(",", row));
            }
            return csv;
        }

        private String getValueOrDefault(List<String> row, int index) {
            if (index < 0 || index >= row.size()) {
                return "";
            }
            return row.get(index);
        }

        private static List<String> splitRow(String row) {
            return Arrays.asList(row.split(","));
        }
    }
}