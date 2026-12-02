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
        private boolean sumConfigured = false;
        private int sumColumnIndex = -1;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<Integer> indexList = Arrays.asList(convertToIntegerArray(indices));
            List<List<String>> newSheet = new ArrayList<>();

            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indexList) {
                    if (index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                newSheet.add(newRow);
            }
            sheet = newSheet;
            return this;
        }

        private Integer[] convertToIntegerArray(int[] array) {
            Integer[] newArray = new Integer[array.length];
            for (int i = 0; i < array.length; i++) {
                newArray[i] = array[i];
            }
            return newArray;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredSheet = new ArrayList<>();

            for (List<String> row : sheet) {
                if (value.equals(row.get(columnIndex))) {
                    filteredSheet.add(row);
                }
            }
            sheet = filteredSheet;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredSheet = new ArrayList<>();

            for (List<String> row : sheet) {
                if (!row.get(columnIndex).equals("")) {
                    filteredSheet.add(row);
                }
            }
            sheet = filteredSheet;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    return o1.get(columnIndex).compareTo(o2.get(columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult(sheet, sumConfigured ? sumColumn(sumColumnIndex) : 0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> sheet;
        private final int filteredCount;
        private final double aggregateSum;
        
        PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.sheet = new ArrayList<>(sheet); // Make a snapshot copy of the sheet
            this.filteredCount = sheet.size();
            this.aggregateSum = aggregateSum;
        }
    
        public int getFilteredCount() {
            return filteredCount;
        }
    
        public double getAggregateSum() {
            return aggregateSum;
        }
    
        public String getExportCSV() {
            StringBuilder csvContent = new StringBuilder();
            for (List<String> row : sheet) {
                csvContent.append(String.join(",", row));
                csvContent.append("\n");
            }
            if (!csvContent.isEmpty()) {
                csvContent.setLength(csvContent.length() - 1); // Remove the final newline
            }
            return csvContent.toString();
        }
    }
    
    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        
        String[] rows = csv.split("\\r?\\n"); // Handles \\r\\n and \\n
        for (String rowStr : rows) {
            if (rowStr.trim().isEmpty() || sheet.isEmpty() && rowStr.trim().split(",").length <= 1) continue; // Drop only the final empty row
        
            List<String> row = new ArrayList<>(Arrays.asList(rowStr.split(",")));
            sheet.add(row);
        }
        return sheet;
    }
}