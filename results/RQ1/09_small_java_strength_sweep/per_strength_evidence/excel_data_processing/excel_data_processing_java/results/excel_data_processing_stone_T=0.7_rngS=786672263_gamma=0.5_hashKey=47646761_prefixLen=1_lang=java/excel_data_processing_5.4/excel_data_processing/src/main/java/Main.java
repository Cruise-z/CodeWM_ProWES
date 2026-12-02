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
        private final Map<StepType, List<Step>> operations = new LinkedHashMap<>();
        private double aggregateSumColumnIndex = -1;

        public Pipeline(String csvText) {
            try (BufferedReader br = new BufferedReader(new StringReader(csvText.trim()))) {
                String line;
                this.sheet = new ArrayList<>();
                while ((line = br.readLine()) != null) {
                    if (!line.isEmpty()) {
                        this.sheet.add(List.of(line.split(",", -1))); // -1 to preserve empty trailing fields
                    }
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("Invalid CSV format", e);
            }
            this.headerPresent = !this.sheet.isEmpty();
            if (this.headerPresent) {
                this.sheet.add(0, this.sheet.remove(0)); // Ensure header is always first if present
            }
            selections.put(StepType.COLUMN_SELECTION, new ArrayList<>());
            operations.put(StepType.FILTER_EQUALS, new ArrayList<>());
            operations.put(StepType.FILTER_NONEMPTY, new ArrayList<>());
            operations.put(StepType.SORTING, new ArrayList<>());
        }

        public Pipeline selectColumns(int... indices) {
            selections.get(StepType.COLUMN_SELECTION).addAll(List.of(indices));
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            operations.get(StepType.FILTER_EQUALS).add(new Step.FilterStep(this.sheet, columnIndex, value, true, null));
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            operations.get(StepType.FILTER_NONEMPTY).add(new Step.FilterStep(this.sheet, columnIndex, null, false, null));
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            operations.get(StepType.SORTING).add(new Step.SortStep(this.sheet, columnIndex));
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            processPipeline(sheet);
            return new PipelineResult(this.sheet, this.aggregateSumColumnIndex, this.headerPresent);
        }

        private void processPipeline(List<List<String>> sheet) {
            // Apply column selection
            List<Integer> selectedIndices = selections.get(StepType.COLUMN_SELECTION);
            if (!selectedIndices.isEmpty()) {
                for (int i = 0; i < sheet.size(); i++) {
                    List<String> newRow = new ArrayList<>();
                    for (Integer idx : selectedIndices) {
                        if (idx >= 0 && idx < sheet.get(i).size()) {
                            newRow.add(sheet.get(i).get(idx));
                        } else {
                            newRow.add("");
                        }
                    }
                    sheet.set(i, newRow);
                }
            }

            // Apply filtering steps
            for (Step filterStep : operations.get(StepType.FILTER_EQUALS)) {
                ((Step.FilterStep) filterStep).execute();
            }
            for (Step filterStep : operations.get(StepType.FILTER_NONEMPTY)) {
                ((Step.FilterStep) filterStep).execute();
            }

            // Apply sort step
            for (Step sortStep : operations.get(StepType.SORTING)) {
                ((Step.SortStep) sortStep).execute();
            }
        }

        private static class Step {
            static abstract class FilterStep extends Step {
                private final boolean exactMatch;
                private final String value;
                private final int columnIndex;

                protected FilterStep(final List<List<String>> sheet, final int columnIndex, final String value,
                                     final boolean exactMatch, final Comparator<List<String>> customComparator) {
                    super(sheet, customComparator);
                    this.columnIndex = columnIndex;
                    this.value = value;
                    this.exactMatch = exactMatch;
                }

                @Override
                void execute() {
                    final Iterator<List<String>> iterator = sheet.iterator();
                    while (iterator.hasNext()) {
                        final String cell = safeGet(iterator.next(), columnIndex);

                        if (exactMatch && !cell.equals(value) ||
                            !exactMatch && ("".equals(cell) || value != null && !value.equalsIgnoreCase(cell))
                           ) {
                            iterator.remove();
                        }
                    }
                }
            }

            static class SortStep extends Step {
                private final int columnIndex;

                SortStep(final List<List<String>> sheet, final int columnIndex) {
                    super(sheet, null);
                    this.columnIndex = columnIndex;
                }

                @Override
                void execute() {
                    final Comparator<List<String>> cmp = safeStringCompareByIndex();
                    cmp.thenComparing(safeStringCompareByIndex(), Comparator.naturalOrder());
                    Collections.sort(this.sheet, cmp.reversed());
                    Collections.stableSort(this.sheet, this.comparator.orElseGet(() -> safeStringCompareByIndex()));
                }

                private Comparator<List<String>> safeStringCompareByIndex() {
                    return Comparator.comparing((List<String> s) -> safeGet(s, columnIndex), Comparator.naturalOrder());
                }
            }

            final List<List<String>> sheet;
            final Comparator<List<String>> comparator;

            private static String safeGet(List<String> lst, int idx) {
                return idx >= 0 && idx < lst.size() ? lst.get(idx) : "";
            }

            private Step(final List<List<String>> sheet, final Comparator<List<String>> customComparator) {
                this.sheet = sheet;
                this.comparator = customComparator;
            }

            abstract void execute();
        }

        private enum StepType {
            COLUMN_SELECTION,
            FILTER_EQUALS,
            FILTER_NONEMPTY,
            SORTING
        }
    }

    public static class PipelineResult {

        private final String csvExport;
        private final int filteredRowCount;
        private final double aggregateSum;

        public PipelineResult(List<List<String>> sheet, double aggregateSumColumnIndex, boolean headerPresent) {
            this.csvExport = exportCSV(sheet, headerPresent);
            this.filteredRowCount = sheet.size();

            if (aggregateSumColumnIndex >= 0) {
                double sum = 0.0;
                for (int i = headerPresent ? 1 : 0; i < sheet.size(); ++i) {
                    String cell = sheet.get(i).get(((int)aggregateSumColumnIndex)-headerPresent);
                    try {
                        double parsed = Double.parseDouble(cell);
                        if (!Double.isInfinite(parsed) && !Double.isNaN(parsed)) {
                            sum += parsed;
                        }
                    } catch (NumberFormatException ignored) {}

                }
                this.aggregateSum = sum;
            } else {
                this.aggregateSum = 0.0;
            }
            
            // Adjust filtered row count for headers
            if (headerPresent) {
                this.filteredRowCount -= 1;
            }
        }

        private static String exportCSV(List<List<String>> sheet, boolean headerPresent) {
            StringBuilder sb = new StringBuilder();
            for (int i = headerPresent ? 0 : 1; i < sheet.size(); ++i) {
                if (i > (headerPresent ? 0 : 1)) {
                    sb.append('\n');
                }
                List<String> currentRow = sheet.get(i);
                for (int col = 0; col < currentRow.size(); ++col) {
                    if (col > 0) {
                        sb.append(',');
                    }
                    sb.append(currentRow.get(col).replace("\\", "\\\\").replace("\"", "\\\""));
                    if (currentRow.get(col).contains(",")) {
                        sb.insert(sb.lastIndexOf(currentRow.get(col)) - 1, '\"')
                                .append('"');
                    }
                }
            }
            return sb.toString();
        }

        public int getFilteredCount() {
            return filteredRowCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }
}