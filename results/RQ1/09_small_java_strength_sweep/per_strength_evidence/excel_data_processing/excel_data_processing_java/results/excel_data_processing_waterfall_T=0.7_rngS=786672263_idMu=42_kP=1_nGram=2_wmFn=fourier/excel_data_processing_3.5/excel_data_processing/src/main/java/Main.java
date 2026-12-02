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
                .filter(row -> {
                    for (Predicate<List<String>> filter : filters) {
                        if (!filter.test(row)) {
                            return false;
                        }
                    }
                    return true;
                })
                .collect(Collectors.toList());

            if (selectedIndices != null) {
                filteredSheet = filteredSheet.stream()
                    .map(row -> {
                        List<String> selectedRow = new ArrayList<>();
                        for (int index : selectedIndices) {
                            if (index >= 0 && index < row.size()) {
                                selectedRow.add(row.get(index));
                            } else {
                                selectedRow.add("");
                            }
                        }
                        return selectedRow;
                    })
                    .collect(Collectors.toList());
            }

            if (sortColumnIndex != null) {
                filteredSheet.sort(Comparator.comparing(row -> row.get(sortColumnIndex)));
            }

            if (sumColumnIndex != null) {
                this.aggregateSum = filteredSheet.stream()
                    .map(row -> row.get(sumColumnIndex))
                    .filter(cell -> cell.matches("\\d+(\\.\\d+)?"))
                    .mapToDouble(Double::parseDouble)
                    .sum();
            }

            String header = String.join(",", selectedIndices.stream().map(idx -> sheet.get(0).get(idx)).collect(Collectors.toList()));
            String csvExport = header + "\n" + filteredSheet.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));

            return new PipelineResult(filteredSheet.size(), this.aggregateSum, csvExport);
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
        List<List<String>> result = new ArrayList<>();
        for (String line : csv.split("(?<!\\r)\\n")) { // Handles both \r\n and \n
            result.add(Arrays.asList(line.split(",")));
        }
        if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
            result.remove(result.size() - 1); // Drop only trailing empty line(s)
        }
        return result;
    }
}