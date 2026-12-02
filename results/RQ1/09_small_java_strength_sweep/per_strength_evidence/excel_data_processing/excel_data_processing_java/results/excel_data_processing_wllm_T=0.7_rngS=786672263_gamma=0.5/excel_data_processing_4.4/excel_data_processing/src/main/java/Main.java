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
        private int aggregateColIndex = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedSheet.add(selectedRow);
            }
            sheet = selectedSheet;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet.removeIf(row -> columnIndex >= 0 && columnIndex < row.size() ? !value.equals(row.get(columnIndex)) : true);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet.removeIf(row -> columnIndex >= 0 && columnIndex < row.size() ? row.get(columnIndex).isEmpty() : true);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    String v1 = o1.get(columnIndex).toString();
                    String v2 = o2.get(columnIndex).toString();
                    return v1.compareTo(v2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateColIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSnapshot = new ArrayList<>(sheet);
            double sum = aggregateColIndex != -1 ? sumColumn(sheet, aggregateColIndex) : 0.0;
            return new PipelineResult(filteredSnapshot.size(), sum, exportCSV(filteredSnapshot));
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] rows = csv.split("\\r?\\n+");
        for (String rowStr : rows) {
            sheet.add(Arrays.asList(rowStr.split(",")));
        }
        // Drop any completely empty rows, except the header row.
        for (int i = sheet.size() - 1; i > 0; i--) {  
            List<String> row = sheet.get(i);
            if (row.isEmpty() || row.stream().allMatch(String::isEmpty)) {
                sheet.remove(i);
            }
        }
        return sheet;
    }

    private static double sumColumn(List<List<String>> sheet, int index) {
        double sum = 0.0;
        for (List<String> row : sheet) {
            if (index < row.size() && index >= 0) {
                try {
                    sum += Double.parseDouble(row.get(index));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
        }
        return sum;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : sheet) {
            for (int i = 0; i < row.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(row.get(i));
            }
            sb.append("\n");
        }
        // Ensure no trailing newline
        return sb.toString().stripTrailing();
    }
}