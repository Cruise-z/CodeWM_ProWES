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
        return pipeline
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private int[] selectedColumns;
        private int filterColumnEquals = -1;
        private String filterValueEquals = "";
        private int filterColumnNonEmpty = -1;
        private int sortColumn = -1;
        private int aggregateColumn = -1;
        private boolean aggregateEnabled = false;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Main.Pipeline selectColumns(int... indices) {
            selectedColumns = indices;
            return this;
        }

        public Main.Pipeline filterEquals(int columnIndex, String value) {
            filterColumnEquals = columnIndex;
            filterValueEquals = value;
            return this;
        }

        public Main.Pipeline filterNonEmpty(int columnIndex) {
            filterColumnNonEmpty = columnIndex;
            return this;
        }

        public Main.Pipeline sortBy(int columnIndex) {
            sortColumn = columnIndex;
            return this;
        }

        public Main.Pipeline aggregateSum(int columnIndex) {
            aggregateColumn = columnIndex;
            aggregateEnabled = true;
            return this;
        }

        public Main.PipelineResult run() {
            if (selectedColumns != null) {
                sheet = selectColumns(sheet, selectedColumns);
            }
            if (filterColumnEquals >= 0) {
                sheet = filterEquals(sheet, filterColumnEquals, filterValueEquals);
            }
            if (filterColumnNonEmpty >= 0) {
                sheet = filterNonEmpty(sheet, filterColumnNonEmpty);
            }
            if (sortColumn >= 0) {
                sheet = sortBy(sheet, sortColumn);
            }
            double aggregateSum = aggregateEnabled ? sumColumn(sheet, aggregateColumn) : 0.0;
            String exportCSV = exportCSV(sheet);
            return new Main.PipelineResult(sheet.size(), aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\n");
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : lines) {
                List<String> cells = List.of(line.split(",", -1));
                parsedSheet.add(cells);
            }
            // Drop only trailing empty line(s)
            if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }
            return parsedSheet;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    String cell = row.get(j);
                    sb.append(cell);
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    }
                }
                selectedSheet.add(selectedRow);
            }
            return selectedSheet;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < row.size() && value.equals(row.get(col))) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col < row.size() && !row.get(col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            return filteredSheet;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            Collections.sort(sheet, Comparator.comparing(row -> col < row.size() ? row.get(col) : ""));
            return sheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double total = 0.0;
            for (List<String> row : sheet) {
                try {
                    if (col < row.size()) {
                        String cellValue = row.get(col);
                        if (!cellValue.isEmpty()) {
                            total += Double.parseDouble(cellValue);
                        }
                    }
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return total;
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