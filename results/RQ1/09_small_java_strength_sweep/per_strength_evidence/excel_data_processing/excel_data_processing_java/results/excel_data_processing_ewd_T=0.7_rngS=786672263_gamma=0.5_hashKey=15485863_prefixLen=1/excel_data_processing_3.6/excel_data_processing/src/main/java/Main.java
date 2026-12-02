import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    // Public static methods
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

    // Nested Pipeline class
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
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedSheet.add(newRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterRows(columnIndex, (cell -> cell.equals(value)));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterRows(columnIndex, (cell -> !cell.isEmpty()));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, Comparator.comparing(row -> row.get(columnIndex)));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (sumConfigured) {
                computeSum();
            }
            int filteredCount = sheet.size();
            String exportCsv = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : csvText.split("\r?\n")) {
                if (parsedSheet.isEmpty() || !line.isEmpty()) {
                    parsedSheet.add(Arrays.asList(line.split(",", -1)));
                }
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                csvBuilder.append(String.join(",", row));
                if (i < sheet.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }

        private List<List<String>> filterRows(int columnIndex, java.util.function.Predicate<String> predicate) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex < 0 || columnIndex >= row.size()) {
                    throw new IndexOutOfBoundsException("Column index out of range.");
                }
                if (predicate.test(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private void computeSum() {
            for (List<String> row : sheet) {
                if (row.size() <= sumColumnIndex) {
                    continue;
                }
                String cellValue = row.get(sumColumnIndex);
                try {
                    double value = NumberFormat.getInstance().parse(cellValue).doubleValue();
                    aggregateSum += value;
                } catch (ParseException | NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
        }
    }

    // Nested PipelineResult class
    public static class PipelineResult {
        private int filteredCount;
        private double aggregateSum;
        private String exportCsv;

        private PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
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
            return exportCsv;
        }
    }
}