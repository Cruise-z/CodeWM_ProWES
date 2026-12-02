import java.util.*;
import java.util.stream.Collectors;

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
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private Integer[] selectedIndices;
        private List<Integer> filterIndices;
        private List<String> filterValues;
        private List<Integer> nonEmptyFilterIndices;
        private Integer sortByIndex;
        private Integer sumIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedIndices = null;
            this.filterIndices = new ArrayList<>();
            this.filterValues = new ArrayList<>();
            this.nonEmptyFilterIndices = new ArrayList<>();
            this.sortByIndex = null;
            this.sumIndex = null;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(Integer... indices) {
            this.selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(Integer columnIndex, String value) {
            this.filterIndices.add(columnIndex);
            this.filterValues.add(value);
            return this;
        }

        public Pipeline filterNonEmpty(Integer columnIndex) {
            this.nonEmptyFilterIndices.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(Integer columnIndex) {
            this.sortByIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(Integer columnIndex) {
            this.sumIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredAndSorted = processSheet();

            int filteredCount = filteredAndSorted.size();
            double sum = (sumIndex != null) ? this.aggregateSum : 0.0;
            String exportCSV = exportCSV(filteredAndSorted);

            return new PipelineResult(filteredCount, sum, exportCSV);
        }

        private List<List<String>> processSheet() {
            List<List<String>> processed = selectColumns(sheet, this.selectedIndices);
            processed = filterRows(processed, this.filterIndices, this.filterValues);
            processed = filterRows(processed, this.nonEmptyFilterIndices);
            if (this.sortByIndex != null) {
                processed = sortBy(processed, this.sortByIndex);
            }
            if (this.sumIndex != null) {
                this.aggregateSum = sumColumn(processed, this.sumIndex);
            }
            return processed;
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("(?<!\\r)\\n");
            List<List<String>> parsed = new ArrayList<>();
            for (String line : lines) {
                String[] parts = line.split(",");
                parsed.add(Arrays.asList(parts));
            }
            return parsed.subList(0, parsed.size() - 1);
        }

        private String exportCSV(List<List<String>> sheet) {
            return sheet.stream()
                    .map(row -> String.join(",", row))
                    .collect(Collectors.joining("\n"));
        }

        private List<List<String>> selectColumns(List<List<String>> sheet, Integer[] indices) {
            if (indices == null) {
                return sheet;
            }
            return sheet.stream()
                    .map(row -> Arrays.stream(indices)
                            .map(i -> (i < row.size()) ? row.get(i) : "")
                            .collect(Collectors.toList()))
                    .collect(Collectors.toList());
        }

        private List<List<String>> filterRows(List<List<String>> sheet, List<Integer> indices, List<String> values) {
            if (indices.isEmpty() || values.isEmpty()) {
                return sheet;
            }
            return sheet.stream()
                    .filter(row -> {
                        for (int i = 0; i < indices.size(); i++) {
                            if (!row.get(indices.get(i)).equals(values.get(i))) {
                                return false;
                            }
                        }
                        return true;
                    })
                    .collect(Collectors.toList());
        }

        private List<List<String>> filterRows(List<List<String>> sheet, List<Integer> indices) {
            if (indices.isEmpty()) {
                return sheet;
            }
            return sheet.stream()
                    .filter(row -> indices.stream().allMatch(i -> !row.get(i).isEmpty()))
                    .collect(Collectors.toList());
        }

        private List<List<String>> sortBy(List<List<String>> sheet, Integer index) {
            if (index == null) {
                return sheet;
            }
            return sheet.stream()
                    .sorted(Comparator.comparing(row -> row.get(index)))
                    .collect(Collectors.toList());
        }

        private double sumColumn(List<List<String>> sheet, Integer index) {
            if (index == null) {
                return 0.0;
            }
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(index));
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
                }
            }
            return sum;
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
            return this.filteredCount;
        }

        public double getAggregateSum() {
            return this.aggregateSum;
        }

        public String getExportCSV() {
            return this.exportCSV;
        }
    }
}