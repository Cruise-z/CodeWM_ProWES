
import java.util.ArrayList;
import java.util.Arrays;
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

    public static PipelineResult demoPipeline() {
        return new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    static class Pipeline {
        private List<List<String>> rows;
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < rows.size(); i++) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < rows.get(i).size()) {
                        newRow.add(rows.get(i).get(index));
                    }
                }
                rows.set(i, newRow);
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            for (int i = rows.size() - 1; i > 0; i--) { // Skip header
                if (!value.equals(rows.get(i).get(columnIndex))) {
                    rows.remove((int)i);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = rows.size() - 1; i > 0; i--) { // Skip header
                if ("".equals(rows.get(i).get(columnIndex))) {
                    rows.remove((int)i);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows.subList(1, rows.size()), new Comparator<List<String>>() {
                public int compare(List<String> r1, List<String> r2) {
                    String cell1 = r1.get(columnIndex);
                    String cell2 = r2.get(columnIndex);
                    return cell1.compareTo(cell2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumConfigured = true;
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = rows.size() - 1; // Subtracting header
            double aggregateSum = sumConfigured ? sumColumn(rows.subList(1, rows.size()), sumColumnIndex) : 0.0;
            String exportCSV = exportCSV(rows);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }
    }

    static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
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

    private static Sheet parseCSV(String csvText) {
        List<List<String>> rows = new ArrayList<>();
        for (String line : csvText.trim().split("\r?\n")) {
            rows.add(new ArrayList<>(Arrays.asList(line.split(",")));
        }
        return new Sheet(rows);
    }

    private static String exportCSV(Sheet sheet) {
        List<List<String>> rows = sheet.getRows();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows.size(); i++) {
            if (i > 0) sb.append('\n');
            for (int j = 0; j < rows.get(i).size(); j++) {
                if (j > 0) sb.append(',');
                sb.append(rows.get(i).get(j));
            }
        }
        return sb.toString();
    }

    private static Sheet selectColumns(Sheet sheet, int... indices) {
        List<List<String>> newRows = new ArrayList<>();
        for (List<String> oldRow : sheet.getRows()) {
            List<String> newRow = new ArrayList<>();
            for (int index : indices) {
                if (index >= 0 && index < oldRow.size()) {
                    newRow.add(oldRow.get(index));
                }
            }
            newRows.add(newRow);
        }
        return new Sheet(newRows);
    }

    private static Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> newRows = new ArrayList<>();
        newRows.add(sheet.getRows().get(0)); // Add header
        for (int i = 1; i < sheet.getRows().size(); i++) { // Start from 1 to skip header
            if (value.equals(sheet.getRows().get(i).get(col))) {
                newRows.add(sheet.getRows().get(i));
            }
        }
        return new Sheet(newRows);
    }

    private static Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> newRows = new ArrayList<>();
        newRows.add(sheet.getRows().get(0)); // Add header
        for (int i = 1; i < sheet.getRows().size(); i++) { // Start from 1 to skip header
            if (!"".equals(sheet.getRows().get(i).get(col))) {
                newRows.add(sheet.getRows().get(i));
            }
        }
        return new Sheet(newRows);
    }

    private static Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> newRows = new ArrayList<>(sheet.getRows());
        List<List<String>> rowsToSort = newRows.subList(1, newRows.size());
        Collections.sort(rowsToSort, new Comparator<List<String>>() {
            @Override
            public int compare(List<String> r1, List<String> r2) {
                return r1.get(col).compareTo(r2.get(col));
            }
        });
        return new Sheet(newRows);
    }

    private static double sumColumn(List<List<String>> rows, int col) {
        double sum = 0.0;
        for (int i = 0; i < rows.size(); i++) { // Start from 1 to skip header
            try {
                sum += Double.parseDouble(rows.get(i).get(col));
            } catch (NumberFormatException e) {
                // Ignore non-parseable values
            }
        }
        return sum;
    }
    
    static class Sheet {
        private final List<List<String>> rows;

        private Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        List<List<String>> getRows() {
            return rows;
        }
    }
}