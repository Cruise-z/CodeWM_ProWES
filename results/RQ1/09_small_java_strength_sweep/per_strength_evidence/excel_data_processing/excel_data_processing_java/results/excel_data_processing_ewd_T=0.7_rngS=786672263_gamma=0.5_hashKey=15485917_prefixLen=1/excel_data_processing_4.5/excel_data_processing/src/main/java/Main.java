import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        String demoCsv = "region,product,qty,price\n" +
                         "US,Widget,3,9.99\n" +
                         "EU,Widget,2,8.50\n" +
                         "US,Gadget,,12.00\n" +
                         "US,Widget,foo,7.25\n" +
                         "APAC,Widget,5,8.00\n" +
                         "US,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsv);
        return pipeline.selectColumns(0, 1, 2)
                       .filterEquals(0, "US")
                       .filterEquals(1, "Widget")
                       .filterNonEmpty(2)
                       .sortBy(2)
                       .aggregateSum(2)
                       .run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private int[] selectedIndices;
        private String aggregateColumnValue;
        private boolean aggregateEnabled;

        public Pipeline(String csvText) {
            String[] lines = csvText.trim().replaceAll("\r\n", "\n").split("\n");
            if (!lines[lines.length - 1].isEmpty()) {
                sheet = parseCSV(lines[0]);
                for (int i = 1; i < lines.length; i++) {
                    sheet.add(parseCSV(lines[i]));
                }
            } else {
                sheet = parseCSV(lines[0]);
                for (int i = 1; i < lines.length - 1; i++) {
                    sheet.add(parseCSV(lines[i]));
                }
            }
        }

        private List<String> parseCSV(String csvLine) {
            String[] cells = csvLine.split(",", -1);
            List<String> parsed = new ArrayList<>();
            Collections.addAll(parsed, cells);
            return parsed;
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filter(col -> col.get(columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filter(col -> !col.get(columnIndex).isEmpty());
            return this;
        }

        private void filter(Comparator<List<String>> condition) {
            if (selectedIndices != null) {
                sheet = selectColumnsInternal(selectedIndices, sheet);
            }
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (((condition.compare(row, null)) == 0)) {
                    filteredSheet.add(row);
                }
            }
            sheet = filteredSheet;
        }

        private List<List<String>> selectColumnsInternal(int[] indices, List<List<String>> sheetData) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheetData) {
                List<String> filteredRow = new ArrayList<>();
                for (int i : indices) {
                    if (i >= 0 && i < row.size()) {
                        filteredRow.add(row.get(i));
                    }
                }
                result.add(filteredRow);
            }
            return result;
        }

        public Pipeline sortBy(int columnIndex) {
            if (selectedIndices != null) {
                sheet = selectColumnsInternal(selectedIndices, sheet);
            }
            Collections.sort(sheet, Comparator.comparing(row -> {
                try {
                    return row.get(columnIndex);
                } catch (Exception e) {
                    return "";
                }
            }));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateEnabled = true;
            aggregateColumnValue = Integer.toString(columnIndex);
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                sheet = selectColumnsInternal(selectedIndices, sheet);
            }
            int filteredCount = sheet.size();
            double aggregateSum = 0.0;
            if (aggregateEnabled) {
                int indexToSum = Integer.parseInt(aggregateColumnValue);
                aggregateSum = sumColumnInternal(indexToSum);
            }
            String export = getCSVInternal();
            return new PipelineResult(filteredCount, aggregateSum, export);
        }

        private String getCSVInternal() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    if (j == row.size() - 1) {
                        sb.append(row.get(j));
                    } else {
                        sb.append(row.get(j)).append(",");
                    }
                }
                if (i != sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }

        private double sumColumnInternal(int col) {
            double total = 0.0;
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    total += value;
                } catch (NumberFormatException e) {
                    // Ignore non-parsable values
                }
            }
            return total;
        }

    }

    public static class PipelineResult {
        private int filteredCount;
        private double aggregateSum;
        private String export;

        PipelineResult(int filteredCount, double aggregateSum, String export) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.export = export;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return export;
        }

    }
}