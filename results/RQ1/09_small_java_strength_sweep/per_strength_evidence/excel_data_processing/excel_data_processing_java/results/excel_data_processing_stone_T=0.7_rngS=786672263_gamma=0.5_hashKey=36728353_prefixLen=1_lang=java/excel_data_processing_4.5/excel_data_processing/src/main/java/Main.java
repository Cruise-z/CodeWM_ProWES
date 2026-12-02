import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    private static final String demoCsvFixture = 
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
        return new Pipeline(demoCsvFixture)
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
        private boolean sumConfigured;
        private int sumColumn;
        private double sum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.sumConfigured = false;
            this.sumColumn = -1;
            this.sum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                filteredSheet.add(newRow);
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(getCellSafe(row, columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!("").equals(getCellSafe(row, columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            this.sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    return getCellSafe(o1, columnIndex).compareTo(getCellSafe(o2, columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumn = columnIndex;
            this.sumConfigured = true;
            this.sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    this.sum += Double.parseDouble(getCellSafe(row, columnIndex));
                } catch (NumberFormatException ignored) {}
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, sumConfigured, sumColumn, sum);
        }

        private String getCellSafe(List<String> row, int columnIndex) {
            if (columnIndex >= 0 && columnIndex < row.size()) {
                return row.get(columnIndex);
            } else {
                return "";
            }
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final boolean sumConfigured;
        private final int sumColumn;
        private final double sum;

        public PipelineResult(List<List<String>> rows, boolean sumConfigured, int sumColumn, double sum) {
            this.rows = new ArrayList<>(rows);
            this.sumConfigured = sumConfigured;
            this.sumColumn = sumColumn;
            this.sum = sum;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return sumConfigured ? sum : 0.0;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                if (rows.indexOf(row) < rows.size() - 1) {
                    csvBuilder.append("\n");
                }
            }
            return csvBuilder.toString();
        }
    }

    private static Sheet parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        Sheet sheet = new Sheet(Arrays.asList(lines[0].split(",")));

        for (int i = 1; i < lines.length; i++) {
            String line = lines[i];
            if (!line.trim().isEmpty() || i != lines.length - 1) {
                String[] cells = line.split(",");
                List<String> cellList = new ArrayList<>(Arrays.asList(cells));
                sheet.addRow(cellList);
            }
        }

        return sheet;
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append(sheet.getHeader()).append("\n");
        for (List<String> row : sheet.getRows()) {
            for (int i = 0; i < row.size(); i++) {
                csvBuilder.append(row.get(i));
                if (i < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            csvBuilder.append("\n");
        }
        return csvBuilder.toString();
    }

    private static class Sheet {
        private final List<String> header;
        private final List<List<String>> rows;

        public Sheet(List<String> header) {
            this.header = new ArrayList<>(header);
            this.rows = new ArrayList<>();
        }

        public void addRow(List<String> row) {
            this.rows.add(row);
        }

        public String getHeader() {
            StringBuilder headerBuilder = new StringBuilder();
            for (int i = 0; i < header.size(); i++) {
                headerBuilder.append(header.get(i));
                if (i < header.size() - 1) {
                    headerBuilder.append(",");
                }
            }
            return headerBuilder.toString();
        }

        public List<List<String>> getRows() {
            return new ArrayList<>(rows);
        }
    }
}