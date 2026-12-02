import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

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
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            if (!line.isEmpty()) {
                sheet.add(Arrays.asList(line.split(",", -1)));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            List<String> row = sheet.get(i);
            for (int j = 0; j < row.size(); j++) {
                csvBuilder.append(row.get(j));
                if (j < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            if (i < sheet.size() - 1) {
                csvBuilder.append("\n");
            }
        }
        return csvBuilder.toString();
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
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
        return selectedSheet;
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (row.size() > col && (row.get(col) == null || row.get(col).equals(value))) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        List<List<String>> filteredSheet = new ArrayList<>();
        for (List<String> row : sheet) {
            if (row.size() > col && !(row.get(col) == null || row.get(col).isEmpty())) {
                filteredSheet.add(row);
            }
        }
        return filteredSheet;
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        Collections.sort(sheet, new Comparator<List<String>>() {
            @Override
            public int compare(List<String> row1, List<String> row2) {
                if (row1.size() <= col || row2.size() <= col) {
                    return 0;
                }
                return row1.get(col).compareTo(row2.get(col));
            }
        });
        return sheet;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            if (row.size() > col) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }
        return sum;
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.sheet = selectColumns(this.sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.sheet = filterEquals(this.sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.sheet = filterNonEmpty(this.sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sheet = sortBy(this.sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = this.sheet.size();
            double aggregateSum = this.sumConfigured ? sumColumn(this.sheet, this.sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(this.sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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