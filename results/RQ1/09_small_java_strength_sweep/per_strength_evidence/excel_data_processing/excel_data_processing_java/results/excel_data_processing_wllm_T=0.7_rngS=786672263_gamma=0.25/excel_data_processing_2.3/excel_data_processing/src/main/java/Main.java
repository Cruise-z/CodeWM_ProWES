
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    public static void main(String[] args) {
        // Runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    private static class Pipeline {
        private List<List<String>> sheet;
        private boolean[] selectedColumns;
        private List<Integer> filtersEqual;
        private List<Integer> filtersNonEmpty;
        private Integer sortByCol;
        private Integer aggregateSumCol;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            Arrays.fill(selectedColumns, true);
            this.filtersEqual = new ArrayList<>();
            this.filtersNonEmpty = new ArrayList<>();
            this.sortByCol = null;
            this.aggregateSumCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filtersEqual.add(columnIndex);
            filtersEqual.add(value.length());
            for (char c : value.toCharArray()) {
                filtersEqual.add((int) c);
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filtersNonEmpty.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByCol = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSheet = new ArrayList<>(sheet);

            // Apply column selection
            if (!Arrays.stream(selectedColumns).allMatch(b -> b)) {
                filteredSheet = selectColumns(filteredSheet, selectedColumns);
            }

            // Apply equal filters
            for (int i = 0; i < filtersEqual.size(); i += filtersEqual.get(i) + 1) {
                int columnIndex = filtersEqual.get(i);
                String value = new String(filtersEqual.subList(i + 1, i + 1 + filtersEqual.get(i)).stream()
                        .mapToInt(Integer::intValue)
                        .mapToObj(c -> (char) c)
                        .toArray(Character[]::new));
                filteredSheet = filterEquals(filteredSheet, columnIndex, value);
            }

            // Apply non-empty filters
            for (int columnIndex : filtersNonEmpty) {
                filteredSheet = filterNonEmpty(filteredSheet, columnIndex);
            }

            // Apply sort
            if (sortByCol != null) {
                filteredSheet = sortBy(filteredSheet, sortByCol);
            }

            // Calculate aggregated sum
            double aggregateSum = 0.0;
            if (aggregateSumCol != null) {
                aggregateSum = sumColumn(filteredSheet, aggregateSumCol);
            }

            // Prepare result
            return new PipelineResult(filteredSheet, aggregateSum);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csvText.split("(\r\n?|\n)");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    sheet.add(Arrays.asList(line.split(",", -1)));
                }
            }
            return sheet;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                csvBuilder.append(String.join(",", row));
                csvBuilder.append("\n");
            }
            return csvBuilder.toString().trim();
        }

        private static List<List<String>> selectColumns(List<List<String>> sheet, boolean[] indices) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int i = 0; i < indices.length; i++) {
                    if (indices[i]) {
                        newRow.add(row.get(i));
                    }
                }
                result.add(newRow);
            }
            return result;
        }

        private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (value.equals(row.get(col))) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    result.add(row);
                }
            }
            return result;
        }

        private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
            List<List<String>> result = new ArrayList<>(sheet);
            Collections.sort(result, Comparator.comparing(list -> list.get(col)));
            return result;
        }

        private static double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(List<List<String>> sheet, double aggregateSum) {
            this.filteredCount = sheet.size() - 1; // Exclude header
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet.subList(1, sheet.size())); // Exclude header from export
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