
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
              "region,product,qty,price\n"
            + "US,Widget,3,9.99\n"
            + "EU,Widget,2,8.50\n"
            + "US,Gadget,,12.00\n"
            + "US,Widget,foo,7.25\n"
            + "APAC,Widget,5,8.00\n"
            + "US,Widget,1,";
        
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    private static class Pipeline {
        private List<List<String>> sheet;
        private Integer[] selectedIndices;
        private List<Integer> filtersEquals;
        private List<Integer> filtersNonEmpty;
        private Integer sortByCol;
        private Integer aggregateCol;
        private Double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.stream(indices).boxed().toArray(Integer[]::new);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (filtersEquals == null) {
                filtersEquals = new ArrayList<>();
            }
            filtersEquals.add(columnIndex);
            filtersEquals.add(Arrays.asList("=", value).indexOf(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (filtersNonEmpty == null) {
                filtersNonEmpty = new ArrayList<>();
            }
            filtersNonEmpty.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            applySelection();
            applyFilters();
            applySort();
            applyAggregation();
            return new PipelineResult(sheet, aggregateSum);
        }

        private void applySelection() {
            if (selectedIndices != null) {
                sheet = sheet.stream()
                             .map(row -> Arrays.stream(selectedIndices)
                                               .map(i -> (i < row.size()) ? row.get(i) : "")
                                               .toList())
                             .toList();
            }
        }

        private void applyFilters() {
            if (filtersEquals != null) {
                for (int i = 0; i < filtersEquals.size(); i += 2) {
                    int col = filtersEquals.get(i);
                    String val = filtersEquals.get(i + 1).toString();
                    sheet = sheet.stream()
                                 .filter(row -> (col < row.size()) ? row.get(col).equals(val) : "".equals(val))
                                 .toList();
                }
            }
            if (filtersNonEmpty != null) {
                for (int col : filtersNonEmpty) {
                    sheet = sheet.stream()
                                 .filter(row -> (col < row.size()) ? !row.get(col).isEmpty() : false)
                                 .toList();
                }
            }
        }

        private void applySort() {
            if (sortByCol != null && sheet.size() > 0) {
                Collections.sort(sheet, Comparator.comparing(row -> (sortByCol < row.size()) ? row.get(sortByCol) : ""));
            }
        }

        private void applyAggregation() {
            if (aggregateCol != null && sheet.size() > 0) {
                aggregateSum = sheet.stream()
                                    .mapToDouble(row -> (aggregateCol < row.size()) 
                                        ? parseDoubleOrDefault(row.get(aggregateCol), 0.0)
                                        : 0.0)
                                    .sum();
            } else {
                aggregateSum = 0.0;
            }
        }

        private static double parseDoubleOrDefault(String str, double defaultValue) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            String[] rows = csvText.split("(?<=\n)|(?=\n)");
            for (String row : rows) {
                row = row.trim();
                if (row.isEmpty()) {
                    continue;
                }
                result.add(Arrays.asList(row.split(",", -1)));
            }
            return result;
        }
    }

    private static class PipelineResult {
        private final List<List<String>> rowsSnapshot;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rowsSnapshot, double aggregateSum) {
            this.rowsSnapshot = rowsSnapshot;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return rowsSnapshot.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : rowsSnapshot) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(',');
                    }
                }
                csvBuilder.append('\n');
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.setLength(csvBuilder.length() - 1); // Remove the last newline
            }
            return csvBuilder.toString();
        }
    }
}