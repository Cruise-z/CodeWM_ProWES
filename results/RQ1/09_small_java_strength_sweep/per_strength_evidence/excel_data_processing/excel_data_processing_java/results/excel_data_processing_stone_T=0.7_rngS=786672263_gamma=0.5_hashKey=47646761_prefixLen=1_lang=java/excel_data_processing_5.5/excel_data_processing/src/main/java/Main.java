import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public static Main.PipelineResult demoPipeline() {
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
        private final List<List<String>> sheet;
        private final boolean headerPresent;
        private final Map<StepType, List<Integer>> selections = new LinkedHashMap<>();
        private final Map<StepType, List<Step>> operations = new LinkedHashMap<>(StepType.values().length);

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.headerPresent = !this.sheet.isEmpty() && !this.sheet.get(0).get(0).trim().isEmpty();
            if (headerPresent) {
                this.sheet.remove(0);
            }
            for (StepType type : StepType.values()) {
                this.operations.put(type, new ArrayList<>());
            }
            this.selections.put(StepType.COLUMN_SELECTION, new ArrayList<>());
        }

        public Pipeline selectColumns(int... indices) {
            this.selections.computeIfPresent(StepType.COLUMN_SELECTION, (key, existing) -> {
                for (int index : indices) {
                    existing.add(index);
                }
                return existing;
            });
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.operations.get(StepType.FILTERING)
                .add(new Step.FilterStep((row) -> value != null ? row.getOrDefault(columnIndex, "").equals(value) : false));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.operations.get(StepType.FILTERING)
                .add(new Step.FilterStep((row) -> !row.getOrDefault(columnIndex, "").isEmpty()));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.operations.get(StepType.SORTING)
                .add(new Step.SortStep((row) -> row.getOrDefault(columnIndex, "").compareTo(row2 -> row2.getOrDefault(columnIndex, ""), Collections::naturalOrder));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.operations.get(StepType.AGGREGATION)
                .add(new Step.AggregateStep((row) -> {
                    try {
                        return Double.parseDouble(row.getOrDefault(columnIndex, "0"));
                    } catch (NumberFormatException e) {
                        return 0.0;
                    }
                }));
            return this;
        }

        public PipelineResult run() {
            // Apply column selection
            if (!this.selections.isEmpty() && !this.selections.get(StepType.COLUMN_SELECTION).isEmpty()) {
                this.sheet.forEach(this::performColumnSelection);
            }

            // Apply filtering
            for (Step filter : this.operations.get(StepType.FILTERING)) {
                for (Iterator<List<String>> rowIterator = this.sheet.iterator(); rowIterator.hasNext(); ) {
                    List<String> currentRow = rowIterator.next();
                    if (!(Boolean) filter.execute(currentRow)) {
                        rowIterator.remove();
                    }
                }
            }

            // Apply stable sorting
            for (Step.SortStep comparator : this.operations.get(StepType.SORTING)) {
                this.sheet.sort(comparator.comparator());
            }

            // Calculate aggregation result
            double sum = 0.0;
            for (Step aggregation : this.operations.get(StepType.AGGREGATION)) {
                for (List<String> currentRow : this.sheet) {
                    Double value = (Double) aggregation.execute(currentRow);
                    sum += value;
                }
            }

            // Prepare result snapshot
            return new PipelineResult(this.exportCSV(), this.sheet.size(), sum);
        }

        private void performColumnSelection(List<String> currentRow) {
            if (!currentRow.isEmpty()) {
                for (int i = currentRow.size(); --i >= 0;) {
                    if (!this.selections.get(StepType.COLUMN_SELECTION).contains(i)) {
                        currentRow.remove(i);
                    }
                }
            }
        }

        private static class Row implements Comparable<Row> {
            private final String key;
            private final Comparator<Row> comparator;

            Row(final String key, final Comparator<Row> comparator) {
                this.key = key;
                this.comparator = comparator;
            }

            @Override
            public int compareTo(Row rhs) {
                return this.comparator.apply(this, rhs);
            }

            @Override
            public String toString() {
                return key;
            }
        }

        private enum StepType {
            COLUMN_SELECTION,
            FILTERING,
            SORTING,
            AGGREGATION
        }

        private interface Step {
            Object execute(Map<Integer, String> currentRow);
        }

        private static class FilterStep implements Step {
            private final Predicate predicate;

            FilterStep(final Predicate predicate) {
                this.predicate = predicate;
            }

            @Override
            public Boolean execute(Map<Integer, String> currentRow) {
                return predicate.test(currentRow);
            }
        }

        private static class SortStep implements Step {
            private final Comparator<Map<Integer, String>> rowKeyComparator;

            private SortStep(final Comparator<Map<Integer, String>> rowKeyComparator) {
                this.rowKeyComparator = rowKeyComparator;
            }

            public Comparator<Map<Integer, String>> comparator() {
                return rowKeyComparator;
            }

            @Override
            public Object execute(Map<Integer, String> currentRow) {
                throw new UnsupportedOperationException("Not meant to be executed here.");
            }
        }

        private static class AggregateStep implements Step {
            private final Mapper mapper;

            private AggregateStep(Mapper function) {
                this.mapper = function;
            }

            @Override
            public double execute(Map<Integer, String> currentRow) {
                return (double) mapper.mapToValue(currentRow);
            }
        }

        @FunctionalInterface
        private interface Predictor {
            boolean predict(Map<Integer, String> currentRow);
        }

        @FunctionalInterface
        private interface Mapper {
            double mapToValue(Map<Integer, String> currentRow);
        }

        @FunctionalInterface
        private interface RowKeyFunction {
            Row extractRowKey(final int columnIndex, final Comparator<Map<Integer, String>> rowKeyComparator);
        }
    }

    public static class PipelineResult {
        private final String csvResult;
        private final int filteredRowCount;
        private final double aggregateSum;

        public PipelineResult(String csvResult, int filteredRowCount, double aggregateSum) {
            this.csvResult = csvResult;
            this.filteredRowCount = filteredRowCount;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredRowCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvResult;
        }
    }

    private static Sheet parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new StringReader(csv.replace("\r\n", "\n")))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",", -1);
                for (int i = 0; i < values.length; ++i) {
                    values[i] = clean(values[i]);
                    if (values[i] == null || "".equals(clean(values[i])) || "null".equalsIgnoreCase(clean(values[i]))) {
                        values[i] = ""; 
                    }
                }
                sheet.add(List.of(values));
            }
            // Trim trailing empty lines
            while (!sheet.isEmpty() && sheet.get(sheet.size() - 1).stream().allMatch(e -> e.trim().isEmpty())) {
                sheet.remove(sheet.size() - 1);
            }
        } catch (IOException ignore) {}
        
        return new Sheet(sheet);
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            for (int j = 0; j < sheet.get(0).size(); j++) {
                appendEscaped(sb, clean(sheet.get(i).get(j))); 
                if (j < sheet.get(0).size() - 1) {
                    sb.append(',');
                }
            }
            if (i < sheet.size() - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    private static void appendEscaped(StringBuilder builder, String value) {
        if (builder == null || "".equalsIgnoreCase(clean(value))
           || "null".equalsIgnoreCase(clean(value))
           || clean(value) == null) {
            return;
        }
        builder.append(clean(value)
                     .replaceAll("\"", "\\\\\""));
    }

    private static String clean(String s) {
        if ("".equalsIgnoreCase(s) || "null".equalsIgnoreCase(s)) {
            return null;
        }
        return s;
    }

    private static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = rows;
        }

        public List<List<String>> getRows() {
            return new ArrayList<>(rows);
        }
    }
}