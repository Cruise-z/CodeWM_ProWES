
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
                                        ? parseNumber(row.get(aggregateCol)) 
                                        : 0.0)
                                    .sum();
            } else {
                aggregateSum = 0.0;
            }
        }

        private double parseNumber(String s) {
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csvText.split("(?<=\n)|(?=\n)")) {
                // handle \r\n
                if (line.equals("\r\n") || line.equals("\n")) continue;
                // split on ',' preserving empty cells between commas
                String[] cells = line.split(",", -1);
                result.add(Arrays.asList(cells));
            }
            return result;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> resultRows;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> resultRows, double aggregateSum) {
            this.resultRows = resultRows;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return resultRows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : resultRows) {
                if (sb.length() > 0) sb.append("\n");
                for (int i = 0; i < row.size(); i++) {
                    if (i > 0) sb.append(",");
                    sb.append(row.get(i));
                }
            }
            return sb.toString();
        }
    }
}