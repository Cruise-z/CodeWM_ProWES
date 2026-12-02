import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String DEMO_CSV_FIXTURE =
            "\"region,product,qty,price\"\n" +
            "\"US,Widget,3,9.99\"\n" +
            "\"EU,Widget,2,8.50\"\n" +
            "\"US,Gadget,,12.00\"\n" +
            "\"US,Widget,foo,7.25\"\n" +
            "\"APAC,Widget,5,8.00\"\n" +
            "\"US,Widget,1,\"";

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
        private final String csvText;
        private final List<List<String>> rows;
        private List<Integer> selectedIndices;
        private final boolean[] filters;
        private Integer sumCol;
        private Integer sortOrderCol;

        public Pipeline(String csvText) {
            this.csvText = csvText;
            this.rows = parseCSV(csvText);
            this.selectedIndices = null;
            this.filters = new boolean[rows.get(0).size()];
            for (int i = 0; i < this.filters.length; i++) {
                this.filters[i] = true;
            }
            this.sumCol = null;
            this.sortOrderCol = null;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filters[columnIndex] = false;
            for (int i = 1; i < rows.size(); i++) {
                if (!value.equals(rows.get(i).get(columnIndex))) {
                    rows.set(i, null);
                }
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            for (int i = 1; i < rows.size(); i++) {
                if ("".equals(rows.get(i).get(columnIndex))) {
                    rows.set(i, null);
                }
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sortOrderCol = columnIndex;
            Collections.sort(rows.subList(1, rows.size()), new Comparator<List<String>>() {
                @Override
                public int compare(List<String> r1, List<String> r2) {
                    return r1.get(sortOrderCol).compareTo(r2.get(sortOrderCol));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumCol = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = 0;
            double aggregateSum = 0.0;
            StringBuilder exportCSV = new StringBuilder();

            // Filter and process
            for (int i = 0; i < rows.size(); i++) {
                List<String> currentRow = rows.get(i);
                if (currentRow == null) continue;

                boolean passesAllFilters = true;
                for (int col = 0; col < currentRow.size(); col++) {
                    if (!filters[col] && !valueEquals(rows.get(i).get(col), "")) {
                        passesAllFilters = false;
                        break;
                    }
                }

                if (passesAllFilters) {
                    filteredCount++;

                    if (sumCol != null) {
                        try {
                            String cell = selectedIndices != null ? currentRow.get(selectedIndices.indexOf(sumCol)) : currentRow.get(sumCol);
                            aggregateSum += Double.parseDouble(cell);
                        } catch (NumberFormatException ignored) {}
                    }

                    if (exportCSV.length() > 0) {
                        exportCSV.append('\n');
                    }

                    if (selectedIndices != null) {
                        for (int idx = 0; idx < selectedIndices.size(); idx++) {
                            if (idx > 0) exportCSV.append(',');
                            exportCSV.append(currentRow.get(selectedIndices.get(idx)));
                        }
                    } else {
                        for (int col = 0; col < currentRow.size(); col++) {
                            if (col > 0) exportCSV.append(',');
                            exportCSV.append(currentRow.get(col));
                        }
                    }
                }
            }

            return new PipelineResult(filteredCount, aggregateSum, exportCSV.toString());
        }

        private boolean valueEquals(String s1, String s2) {
            return (s1 == null && s2 == null) || (s1 != null && s2 != null && s1.equals(s2));
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csv;

        public PipelineResult(int filteredCount, double aggregateSum, String csv) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csv = csv;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csv;
        }
    }

    private static Sheet parseCSV(String csv) {
        Sheet sheet = new Sheet();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            String[] values = line.split(",", -1);
            if (values.length == 0 || (values.length == 1 && "".equals(values[0]))) continue;
            for (int i = 0; i < values.length; i++) {
                values[i] = values[i].replaceAll("^\"|\"$", "").trim();
            }
            sheet.addRow(Arrays.asList(values));
        }
        return sheet;
    }

    private static String exportCSV(Sheet sheet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sheet.getRowSize(); ++i) {
            List<String> cells = sheet.getRow(i);
            for (int j = 0; j < cells.size(); ++j) {
                if (j > 0) sb.append(',');
                sb.append(cells.get(j));
            }
            if (i < sheet.getRowSize() - 1) sb.append('\n');
        }
        return sb.toString();
    }

    private static class Sheet {
        private final List<List<String>> rows = new ArrayList<>();

        public void addRow(List<String> cells) {
            rows.add(cells);
        }

        public List<String> getRow(int index) {
            return rows.get(index);
        }

        public int getRowSize() {
            return rows.size();
        }
    }
}