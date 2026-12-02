import java.text.DecimalFormat;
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

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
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

    static class Pipeline {
        private List<List<String>> rows;
        private int[] selectIndices;
        private int aggregateCol = -1;

        Pipeline(String csvText) {
            rows = parseCSV(csvText);
            selectIndices = null;
            aggregateCol = -1;
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (int i = 0; i < lines.length; i++) {
                if (i == lines.length - 1 && lines[i].isEmpty()) continue;
                String[] cells = lines[i].split(",", -1);
                result.add(Arrays.asList(cells));
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            List<String> lines = new ArrayList<>();
            for (List<String> row : sheet) {
                lines.add(String.join(",", row));
            }
            return String.join("\n", lines);
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < 0 || index >= row.size()) continue;
                    newRow.add(row.get(index));
                }
                result.add(newRow);
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < 0 || col >= row.size()) continue;
                if (row.get(col).equals(value)) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < 0 || col >= row.size()) continue;
                if (!row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>(sheet);
            Collections.sort(result, Comparator.comparing(row -> row.get(col)));
            return result;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (col < 0 || col >= row.size()) continue;
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows = filterEquals(rows, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows = filterNonEmpty(rows, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            rows = sortBy(rows, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (selectIndices != null) {
                rows = selectColumns(rows, selectIndices);
            }
            int filteredCount = rows.size();
            double aggregateSum = (aggregateCol == -1) ? 0.0 : sumColumn(rows, aggregateCol);
            String exportCsv = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }
    }
}