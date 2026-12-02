import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";
        
        Pipeline pipeline = new Pipeline(demoCsvFixture)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);

        return pipeline.run();
    }

    static class Pipeline {
        private List<List<String>> sheet;
        private Integer aggregateColIndex = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, aggregateColIndex != null ? sumColumn(sheet, aggregateColIndex) : 0.0);
        }
    }

    static class PipelineResult {
        private final List<List<String>> sheet;
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.sheet = new ArrayList<>(sheet); // Take a snapshot
            this.aggregateSum = aggregateSum;
            this.filteredCount = this.sheet.size() - 1; // exclude header row
            this.exportCSV = exportCSV(this.sheet.subList(1, this.sheet.size())); // exclude header row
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] rows = csv.split("\\r?\\n"); // handle both "\n" and "\r\n"

        for (String rowStr : rows) {
            if (rowStr.trim().isEmpty() && sheet.isEmpty()) continue; // drop leading empty rows
            List<String> row = new ArrayList<>(Arrays.asList(rowStr.split(",")));
            sheet.add(row);
        }
        return sheet;
    }

    private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
        List<Integer> indexList = new ArrayList<>(indices.length);
        for (int index : indices) indexList.add(index);

        List<List<String>> selectedSheet = new ArrayList<>();

        for (List<String> row : sheet) {
            List<String> newRow = new ArrayList<>(indexList.size());

            for (Integer colIndex : indexList) {
                if (colIndex < row.size())
                    newRow.add(row.get(colIndex));
                else newRow.add(""); // handle out-of-bounds column index
            }
            selectedSheet.add(newRow);
        }
        return selectedSheet;
    }

    private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
        List<List<String>> filteredSheet = new ArrayList<>();

        for (List<String> row : sheet) {
            if (value == null || value.equals(row.get(col)))
                filteredSheet.add(row);
        }
        return filteredSheet;
    }

    private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
        List<List<String>> filteredSheet = new ArrayList<>();

        for (List<String> row : sheet) {
            if (!row.get(col).isEmpty())
                filteredSheet.add(row);
        }
        return filteredSheet;
    }

    private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
        List<List<String>> sortedSheet = new ArrayList<>(sheet);
        sortedSheet.sort((o1, o2) -> Comparator.comparing((List<String> r) -> r.get(col)).compare(o1, o2));
        return sortedSheet;
    }

    private static double sumColumn(List<List<String>> sheet, int col) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            try {
                Double.parseDouble(row.get(col));
            } catch (NumberFormatException e) {
                continue; // ignore non-parseable values
            }
            if (col < row.size())
                sum += Double.parseDouble(row.get(col));
        }
        return sum;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvContent = new StringBuilder();

        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); ++i) {
                csvContent.append(row.get(i));
                if (i != row.size() - 1)
                    csvContent.append(",");
            }
            csvContent.append("\n");
        }
        return csvContent.substring(0, csvContent.length() - 1); // remove trailing newline
    }
}