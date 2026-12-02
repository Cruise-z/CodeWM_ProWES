import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE =
            "\"region,product,qty,price\"\n" +
            "\"US,Widget,3,9.99\"\n" +
            "\"EU,Widget,2,8.50\"\n" +
            "\"US,Gadget,,12.00\"\n" +
            "\"US,Widget,foo,7.25\"\n" +
            "\"APAC,Widget,5,8.00\"\n" +
            "\"US,Widget,1,\"";

    public static void main(String[] args) {
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        return new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class Pipeline {
        private final List<List<String>> sheet;
        private int? aggregateSumColumnIndex = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < sheet.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < sheet.get(i).size()) {
                        newRow.add(sheet.get(i).get(index));
                    }
                }
                sheet.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            for (int i = sheet.size() - 1; i >= 0; i--) {
                if (!value.equals(getCellValue(sheet.get(i), columnIndex))) {
                    sheet.remove((int) i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = sheet.size() - 1; i >= 0; i--) {
                if ("".equals(getCellValue(sheet.get(i), columnIndex))) {
                    sheet.remove((int) i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    return getCellValue(row1, columnIndex).compareTo(getCellValue(row2, columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = 0.0;
            if (aggregateSumColumnIndex != null) {
                for (List<String> row : sheet) {
                    try {
                        double parsedValue = Double.parseDouble(getCellValue(row, aggregateSumColumnIndex));
                        aggregateSum += parsedValue;
                    } catch (NumberFormatException ignored) {}
                }
            }
            String exportedCSV = exportCSV(sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportedCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.trim().split("(?:\\r\\n|\\n|\\r)");
            for (String line : lines) {
                if (!line.isEmpty()) {
                    String[] cells = line.split(",", -1);
                    List<String> row = Arrays.asList(cells);
                    sheet.add(row);
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                for (int j = 0; j < sheet.get(i).size(); j++) {
                    sb.append(sheet.get(i).get(j));
                    if (j < sheet.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }

        private String getCellValue(List<String> row, int columnIndex) {
            return columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex) : "";
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportedCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportedCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportedCSV = exportedCSV;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportedCSV;
        }
    }
}