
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
            filtersEquals.add(filtersEquals.size() - 1, value);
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
            List<List<String>> resultSheet = new ArrayList<>(sheet);

            // Apply column selection
            if (selectedIndices != null) {
                resultSheet = selectColumns(resultSheet, selectedIndices);
            }

            // Apply equal filters
            if (filtersEquals != null) {
                for (int i = 0; i < filtersEquals.size(); i += 2) {
                    int col = filtersEquals.get(i);
                    String value = filtersEquals.get(i + 1);
                    resultSheet = filterEquals(resultSheet, col, value);
                }
            }

            // Apply non-empty filters
            if (filtersNonEmpty != null) {
                for (Integer col : filtersNonEmpty) {
                    resultSheet = filterNonEmpty(resultSheet, col);
                }
            }

            // Apply sort
            if (sortByCol != null) {
                resultSheet = sortBy(resultSheet, sortByCol);
            }

            // Calculate aggregate sum
            if (aggregateCol != null) {
                this.aggregateSum = sumColumn(resultSheet, aggregateCol);
            }

            // Create and return PipelineResult
            return new PipelineResult(resultSheet, this.aggregateSum);
        }

        private List<List<String>> parseCSV(String csv) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csv.split("(\\r?\\n)+")) {
                if (line.isEmpty()) {
                    continue;
                }
                result.add(Arrays.asList(line.split(",", -1)));
            }
            return result;
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, Integer[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (Integer index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                result.add(newRow);
            }
            return result;
        }

        private List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col >= 0 && col < row.size() && value.equals(row.get(col))) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (col >= 0 && col < row.size() && !row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>(sheet);
            Collections.sort(result, Comparator.comparing(row -> row.get(col)));
            return result;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (col >= 0 && col < row.size()) {
                    try {
                        sum += Double.parseDouble(row.get(col));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final List<List<String>> rows;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> rows, Double aggregateSum) {
            this.rows = rows;
            this.aggregateSum = aggregateSum != null ? aggregateSum : 0.0;
        }

        public int getFilteredCount() {
            return rows.size();
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < rows.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }
}