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
        private List<String> headers = new ArrayList<>();
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregatedSum = 0.0;

        private Pipeline(String csvText) {
            rows = parseCSV(csvText, ",");
        }

        private Pipeline selectColumns(int... indices) {
            headers = extractColumns(headers, indices);
            rows = extractRows(rows, indices);
            return this;
        }

        private Pipeline filterEquals(int columnIndex, String value) {
            rows = filterRows(rows, columnIndex, (cell) -> cell.equals(value));
            return this;
        }

        private Pipeline filterNonEmpty(int columnIndex) {
            rows = filterRows(rows, columnIndex, (cell) -> !cell.isEmpty());
            return this;
        }

        private Pipeline sortBy(int columnIndex) {
            rows.sort(Comparator.comparing(row -> row.get(columnIndex), String::compareTo));
            return this;
        }

        private Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregatedSum = sumColumn(new ArrayList<>(rows), columnIndex);
            return this;
        }

        private PipelineResult run() {
            int filteredCount = rows.size();
            List<String> exportCsv = createCsvSnapshot(headers, rows);

            double calculatedSum = sumConfigured ? aggregatedSum : 0.0;

            return new PipelineResult(filteredCount, calculatedSum, exportCsv);
        }

        private double sumColumn(List<List<String>> sheet, int column) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(column));
                } catch (NumberFormatException e) {
                    // Ignore non-numeric cells
                }
            }
            return sum;
        }

        private List<String> extractColumns(List<String> original, int[] indices) {
            List<String> result = new ArrayList<>();
            for (int index : indices) {
                if (index < original.size()) {
                    result.add(original.get(index));
                }
            }
            return result;
        }

        private List<List<String>> extractRows(List<List<String>> original, int[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : original) {
                List<String> newRow = extractColumns(row, indices);
                if (!newRow.isEmpty()) {
                    result.add(newRow);
                }
            }
            return result;
        }

        private List<List<String>> filterRows(List<List<String>> original, int index, java.util.function.Predicate<String> predicate) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : original) {
                if (predicate.test(getSafeCellValue(row, index))) {
                    result.add(row);
                }
            }
            return result;
        }

        private String getSafeCellValue(List<String> row, int index) {
            return index < row.size() ? row.get(index) : "";
        }

        private List<String> createCsvSnapshot(List<String> headers, List<List<String>> rows) {
            List<String> result = new ArrayList<>();
            if (!headers.isEmpty()) {
                result.add(String.join(",", headers));
            }
            for (List<String> row : rows) {
                result.add(String.join(",", row));
            }
            return result;
        }

        private List<List<String>> parseCSV(String csvText, String delimiter) {
            List<String> lines = Arrays.asList(csvText.split("(?:\\r?\\n)+", -1));
            List<String> headers = splitAndClean(lines.get(0), delimiter, false);
            List<List<String>> rows = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                List<String> parsedRow = splitAndClean(lines.get(i), delimiter, false);
                if (!isOnlyEmptyLine(parsedRow) && parsedRow.size() == headers.size()) {
                    rows.add(parsedRow);
                }
            }
            this.headers = headers;
            return rows;
        }

        private boolean isOnlyEmptyLine(List<String> lineContent) {
            for (String cell : lineContent) {
                if (!cell.isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        private List<String> splitAndClean(String row, String delimiter, boolean dropTrailingEmptyLine) {
            List<String> result = new ArrayList<>(Arrays.asList(row.split(delimiter, -1)));
            while (dropTrailingEmptyLine && !result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
                result.remove(result.size() - 1);
            }
            for (int j = 0; j < result.size(); j++) {
                if (result.get(j) == null) {
                    result.set(j, "");
                }
                // Trim whitespace as per CSV standard, though not strictly necessary here due to split behavior
                // result.set(j, result.get(j).strip());
            }
            return result;
        }

    }

}