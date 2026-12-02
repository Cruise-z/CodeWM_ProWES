import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.0");
    public static final String demoCsvFixture =
            "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    public static class PipelineResult {
        private final List<String> filteredRows;
        private final int filteredCount;
        private final double aggregateSum;

        private PipelineResult(List<String> filteredRows, int filteredCount, double aggregateSum) {
            this.filteredRows = filteredRows;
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
            return String.join("\n", filteredRows);
        }
    }

    public static class Pipeline {
        private final List<String> originalRows;
        private int[] selectIndices;
        private int[] filterEqualColumns;
        private String[] filterEqualValues;
        private int[] filterNonEmptyColumns;
        private int sortByColumn;
        private int aggregateSumColumn;
        private boolean hasAggregateSum;

        private Pipeline(String csvText) {
            List<String> lines = Arrays.asList(csvText.split("(?:\\r?\\n)+"));
            lines = lines.stream()
                         .limit(lines.size() - 1) // drop only trailing empty line(s) if present
                         .toArray(String[]::new);
            this.originalRows = lines;
        }

        private Pipeline selectColumns(int... indices) {
            this.selectIndices = indices;
            return this;
        }

        private Pipeline filterEquals(int columnIndex, String value) {
            int newSize = filterEqualColumns == null ? 0 : filterEqualColumns.length;
            int[] newColumns = Arrays.copyOf(filterEqualColumns == null ? new int[0] : filterEqualColumns, newSize + 1);
            newColumns[newSize] = columnIndex;
            this.filterEqualColumns = newColumns;

            String[] newValues = filterEqualValues == null ?
                                    new String[0] : filterEqualValues;
            newValues = Arrays.copyOf(newValues, newValues.length + 1);
            newValues[newValues.length - 1] = value;
            this.filterEqualValues = newValues;
            return this;
        }

        private Pipeline filterNonEmpty(int columnIndex) {
            int newSize = filterNonEmptyColumns == null ? 0 : filterNonEmptyColumns.length;
            int[] newColumns = Arrays.copyOf(
                filterNonEmptyColumns == null ? new int[0] : filterNonEmptyColumns, 
                newSize + 1);
            newColumns[newSize] = columnIndex;
            this.filterNonEmptyColumns = newColumns;
            return this;
        }

        private Pipeline sortBy(int columnIndex) {
            this.sortByColumn = columnIndex;
            return this;
        }

        private Pipeline aggregateSum(int columnIndex) {
            hasAggregateSum = true;
            this.aggregateSumColumn = columnIndex;
            return this;
        }

        private PipelineResult run() {
            List<String> filteredAndSelected = processStages();
            int filteredCount = filteredAndSelected.size();
            double aggregatedSum = hasAggregateSum ?
                                  sumColumn(filteredAndSelected, aggregateSumColumn) :
                                  0.0;
            return new PipelineResult(filteredAndSelected, filteredCount, aggregatedSum);
        }

        private double sumColumn(List<String> sheet, int column) {
            double sum = 0.0;
            for (int row = 0; row < sheet.size(); row++) {
                try {
                    String valueStr = sheet.get(row).split(",", -1)[column];
                    if (!valueStr.trim().isEmpty()) {
                        sum += Double.parseDouble(valueStr);
                    }
                } catch (NumberFormatException e) {
                    continue;  // Ignore non-numeric cells
                }
            }
            return sum;
        }

        private List<String> processStages() {
            List<String> sheet = applySelection(originalRows);
            sheet = applyFilters(sheet);
            applySort(sheet);
            return sheet;
        }

        private List<String> applySelection(List<String> sheet) {
            List<String> result = new ArrayList<>();
            for (int row = 0; row < sheet.size(); row++) {
                String[] cells = sheet.get(row).split(",", -1);
                String[] newLine = new String[selectIndices == null ? cells.length : selectIndices.length];

                if (selectIndices == null) {
                    result.add(sheet.get(row));
                } else {
                    int index = 0;
                    for (; index < selectIndices.length; index++) {
                        int oldIndex = selectIndices[index];
                        newLine[index] = (oldIndex >= 0 && oldIndex < cells.length) ? cells[oldIndex] : "";
                    }
                    result.add(String.join(",", newLine));
                }
            }
            return result;
        }

        private List<String> applyFilters(List<String> sheet) {
            List<String> result = sheet.subList(1, sheet.size());  // Skip headers for filters
            for (int columnIndex = 0; filterEqualColumns != null
                && columnIndex < filterEqualColumns.length; columnIndex++
            ) {
                String filterValue = filterEqualValues[columnIndex];
                final int index = filterEqualColumns[columnIndex];
                final int c = index;

                if (filterValue != null) {
                    result = filterRows(result, (cells -> filterValue.equals(cells[c])));

                }
            }
            for (int columnIndex = 0; filterNonEmptyColumns != null
                && columnIndex < filterNonEmptyColumns.length; columnIndex++
            ) {
                final int index = filterNonEmptyColumns[columnIndex];
                final int c = index;

                if (filterNonEmptyColumns.length > 0) {
                    result = filterRows(result, (cells -> !cells[c].trim().isEmpty()));

                }
            }

            List<String> filteredWithHeader = new ArrayList<>(sheet.subList(0, 1));
            filteredWithHeader.addAll(result);

            return filteredWithHeader;
        }

        private interface RowPredicate {
             boolean test(String[] cells);
        }

        private List<String> filterRows(List<String> sheetRows, RowPredicate predicate) {
             return sheetRows.stream()
                             .filter(row -> predicate.test(
                                   row.split(",", -1)))
                             .toArray(String[]::new);
        }

        private void applySort(List<String> sheet) {
             Collections.sort(sheet, (o1, o2) -> compareCells(o1.split(",", -1)[sortByColumn],
                                                              o2.split(",", -1)[sortByColumn]));
        }

        private int compareCells(String cell1, String cell2) {
             return cell1.compareTo(cell2);
        }

    }

}