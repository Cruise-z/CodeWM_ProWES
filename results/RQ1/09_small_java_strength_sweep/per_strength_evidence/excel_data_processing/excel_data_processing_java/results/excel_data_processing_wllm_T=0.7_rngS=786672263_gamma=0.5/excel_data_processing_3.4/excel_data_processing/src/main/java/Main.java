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
            return index < row.size() ? value.equals(row.get(index)) : "".equals(value);
        }

        private static boolean filterNonEmpty(List<String> row, int index) {
            return index < row.size() ? !row.get(index).isEmpty() : false;
        }

        private static List<List<String>> sortBy(List<List<String>> sheet, int index) {
            List<List<String>> sortedSheet = new ArrayList<>(sheet);
            Collections.sort(sortedSheet, Comparator.comparing(row -> 
                index < row.size() ? row.get(index) : "")
            );
            return sortedSheet;
        }

        private static double sumColumn(List<List<String>> sheet, int index) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                if (index < row.size() && !row.get(index).isEmpty()) {
                    try {
                        sum += Double.parseDouble(row.get(index));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return sum;
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row));
                csv.append("\n");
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
            sheet.removeIf(row -> !filterEquals(row, columnIndex, value));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            hasFilters = true;
            sheet.removeIf(row -> !filterNonEmpty(row, columnIndex));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            hasSort = true;
            sheet.clear();
            sheet.addAll(sortBy(sheet, columnIndex));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            hasAggregate = true;
            aggregateIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            if (!selectedIndices.isEmpty()) {
                sheet.replaceAll(row -> selectColumns(row, selectedIndices));
            }
            if (hasFilters || hasSort || hasAggregate) {
                filteredCount = sheet.size();
                if (hasAggregate && aggregateIndex != null) {
                    aggregateSum = sumColumn(sheet, aggregateIndex);
                }
            }
            return new PipelineResult(sheet, filteredCount, aggregateSum);
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        private PipelineResult(List<List<String>> sheet, int filteredCount, double aggregateSum) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV(sheet);
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row));
                csv.append("\n");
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