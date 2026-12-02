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
        // Entry point; runs a deterministic in-memory demo pipeline and returns normally.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        // Builds and runs the demo pipeline on a fixed CSV fixture.
        return new Pipeline(DEMO_CSV_FIXTURE)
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
        private List<Integer> selectedIndices;
        private List<Predicate<List<String>>> filters;
        private Integer sortColumnIndex;
        private Integer sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedIndices = null;
            this.filters = new ArrayList<>();
            this.sortColumnIndex = null;
            this.sumColumnIndex = null;
            this.aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> row.get(columnIndex).equals(value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> !row.get(columnIndex).isEmpty());
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColumnIndex = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSheet = sheet.stream()
                .skip(1) // Skip header
                .filter(row -> filters.stream().allMatch(filter -> filter.test(row)))
                .collect(Collectors.toList());

            if (selectedIndices != null) {
                filteredSheet = filteredSheet.stream()
                    .map(row -> selectedIndices.stream()
                        .map(index -> index < row.size() ? row.get(index) : "")
                        .collect(Collectors.toList()))
                    .collect(Collectors.toList());
            }

            if (sortColumnIndex != null) {
                Collections.sort(filteredSheet, Comparator.comparing(row -> row.get(sortColumnIndex)));
            }

            int filteredCount = filteredSheet.size();
            String headerRow = String.join(",", selectedIndices != null ?
                sheet.get(0).stream()
                    .filter((col, idx) -> selectedIndices.contains(idx))
                    .collect(Collectors.toList()) :
                sheet.get(0));

            filteredSheet.add(0, Arrays.asList(headerRow.split(",")));

            if (sumColumnIndex != null) {
                this.aggregateSum = filteredSheet.stream()
                    .skip(1) // Skip header
                    .mapToDouble(row -> {
                        try {
                            return Double.parseDouble(row.get(sumColumnIndex));
                        } catch (NumberFormatException e) {
                            return 0.0;
                        }
                    })
                    .sum();
            }

            return new PipelineResult(filteredSheet, filteredCount, this.aggregateSum);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> sheet;
        private final int filteredCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> sheet, int filteredCount, double aggregateSum) {
            this.sheet = sheet;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return sheet.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
        }
    }

    private static List<List<String>> parseCSV(String csv) {
        return Arrays.stream(csv.split("\r?\n"))
            .map(row -> Arrays.asList(row.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$")))
            .collect(Collectors.toList());
    }
}