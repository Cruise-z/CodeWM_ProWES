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
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private final List<List<String>> sheet;
        private final List<Integer> selectedIndices = new ArrayList<>();
        private Integer aggregateIndex = null;

        private boolean hasFilters = false;
        private boolean hasSort = false;
        private boolean hasAggregate = false;

        private int filteredCount = 0;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        private static List<List<String>> parseCSV(String csv) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csv.split("\\r?\\n")) {
                if (!line.trim().isEmpty() || !result.isEmpty()) {
                    result.add(Arrays.asList(line.split(",")));
                }
            }
            return result;
        }

        private static List<String> selectColumns(List<String> row, List<Integer> indices) {
            List<String> selected = new ArrayList<>();
            for (Integer index : indices) {
                if (index < row.size() && index >= 0) {
                    selected.add(row.get(index));
                } else {
                    selected.add("");
                }
            }
            return selected;
        }

        private static boolean filterEquals(List<String> row, int index, String value) {
            return index < row.size() ? row.get(index).equals(value) : "".equals(value);
        }

        private static boolean filterNonEmpty(List<String> row, int index) {
            return index < row.size() ? !row.get(index).isEmpty() : false;
        }

        private static double sumValue(List<String> row, int index) {
            try {
                return Double.parseDouble(row.get(index));
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }

        private static Comparator<List<String>> sortByColumn(int index) {
            return Comparator.comparing(row -> (index < row.size() ? row.get(index) : ""));
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row)).append("\n");
            }
            return csv.length() > 0 ? csv.substring(0, csv.length() - 1) : "";
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices.clear();
            selectedIndices.addAll(Arrays.asList(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            hasFilters = true;
            sheet.removeIf(row -> !filterEquals(selectColumns(row, selectedIndices), columnIndex, value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            hasFilters = true;
            sheet.removeIf(row -> !filterNonEmpty(selectColumns(row, selectedIndices), columnIndex));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            hasSort = true;
            sheet.sort(sortByColumn(columnIndex));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            hasAggregate = true;
            aggregateIndex = columnIndex;
            return this;
        }

        private void performSelection() {
            if (!selectedIndices.isEmpty()) {
                for (int i = 0; i < sheet.size(); i++) {
                    sheet.set(i, selectColumns(sheet.get(i), selectedIndices));
                }
            }
        }

        private void performAggregation() {
            if (hasAggregate && aggregateIndex != null) {
                aggregateSum = sheet.stream()
                        .mapToDouble(row -> sumValue(selectColumns(row, selectedIndices), aggregateIndex))
                        .sum();
            }
        }

        public PipelineResult run() {
            if (hasFilters || hasSort || hasAggregate || !selectedIndices.isEmpty()) {
                if (hasFilters || !selectedIndices.isEmpty()) {
                    filteredCount = sheet.size();
                }

                if (!selectedIndices.isEmpty()) {
                    performSelection();
                }

                if (hasFilters || hasSort || hasAggregate) {
                    filteredCount = sheet.size();
                }

                if (hasSort) {
                    sheet.sort(sortByColumn(hasAggregate ? aggregateIndex : 0));
                }

                if (hasAggregate) {
                    performAggregation();
                }

                return new PipelineResult(sheet, filteredCount, aggregateSum);
            }
            return new PipelineResult(sheet, sheet.size(), 0.0);
        }
    }

    public static class PipelineResult {
        private final List<List<String>> sheet;
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        private PipelineResult(List<List<String>> sheet, int filteredCount, double aggregateSum) {
            this.sheet = sheet;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row)).append("\n");
            }
            return csv.length() > 0 ? csv.substring(0, csv.length() - 1) : "";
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