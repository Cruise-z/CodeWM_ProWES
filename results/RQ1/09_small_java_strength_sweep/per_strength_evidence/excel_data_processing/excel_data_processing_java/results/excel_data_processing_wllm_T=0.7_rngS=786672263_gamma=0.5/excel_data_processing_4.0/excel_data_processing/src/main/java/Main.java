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
            return new PipelineResult(sheet, sumConfigured ? sumColumn(sumColumnIndex) : 0.0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> sheetSnapshot;
        private final int filteredCount;
        private final double aggregateSum;

        private PipelineResult(List<List<String>> sheet, double sum) {
            sheetSnapshot = new ArrayList<>(sheet);
            filteredCount = sheet.size();
            aggregateSum = sum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheetSnapshot) {
                if (sb.length() != 0) sb.append("\n");
                for (int i = 0; i < row.size(); ++i) {
                    sb.append(row.get(i));
                    if (i != row.size() - 1) sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();

        String[] lines = csv.split("\\r?\\n+");
        for (String line : lines) {
            sheet.add(Arrays.asList(line.split(",")));
        }
        // Drop trailing empty line(s)
        for (int i = sheet.size() - 1; i >= 0; i--) {
            List<String> lastLine = sheet.get(i);
            if (lastLine.stream().allMatch(String::isEmpty)) {
                sheet.remove(i);
            } else {
                break;
            }
        }
        return sheet;
    }
}