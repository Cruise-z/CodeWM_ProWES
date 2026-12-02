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
        private final boolean[] selectedColumns;
        private final List<Integer> filterEqualsColumns = new ArrayList<>();
        private final String filterEqualsValue = "";
        private final List<Integer> filterNonEmptyColumns = new ArrayList<>();
        private Integer sortByColumn = null;
        private Integer sumColumn = null;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.selectedColumns = new boolean[sheet.get(0).size()];
            for (int i = 0; i < this.sheet.get(0).size(); ++i) {
                this.selectedColumns[i] = true;
            }
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < this.sheet.get(0).size(); ++i) {
                this.selectedColumns[i] = false;
            }
            for (int idx : indices) {
                if (idx >= 0 && idx < this.sheet.get(0).size()) {
                    this.selectedColumns[idx] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filterEqualsColumns.add(columnIndex);
            this.filterEqualsValue = value;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filterNonEmptyColumns.add(columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortByColumn = columnIndex;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumn = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // Apply column selection
            if (!isIdentitySelection(this.selectedColumns)) {
                this.sheet.forEach(this::applySelection);
            }

            // Apply filtering
            Iterator<List<String>> rowIterator = this.sheet.iterator();
            while (rowIterator.hasNext()) {
                final List<String> currentRow = rowIterator.next();

                for (final int columnIndex : this.filterEqualsColumns) {
                    if (!(columnIndex < currentRow.size()) || !currentRow.get(columnIndex).equals(filterEqualsValue)) {
                        rowIterator.remove();
                        break;
                    }
                }

                for (final int columnIndex : this.filterNonEmptyColumns) {
                    if (!(columnIndex < currentRow.size()) || currentRow.get(columnIndex).equals("")) {
                        rowIterator.remove();
                        break;
                    }
                }
            }

            // Apply sort
            if (this.sortByColumn != null) {
                final int sortByCol = this.sortByColumn;
                this.sheet.sort(Comparator.comparing(row -> safeGetCellContent(sortByCol, row)));
            }

            // Calculate aggregation (sum)
            double sum = 0.0;
            if (this.sumColumn != null) {
                final int colIndex = this.sumColumn;
                for (final List<String> currentRow : this.sheet) {
                    try {
                        double parsedNum = Double.parseDouble(currentRow.get(colIndex));
                        sum += parsedNum;
                    } catch (NumberFormatException ignored) {
                    }
                }
            }

            // Snapshot the rows for result
            String snapshotCSV = exportCSV(sheet);
            
            return new PipelineResult(this.sheet.size(), sum, snapshotCSV);
        }

        private String parseCellContent(String cell) {
            return cell.trim().isEmpty() ? "" : cell.trim();
        }

        private String safeGetCellContent(final int columnIndex, final List<String> currentRow) {
            if (columnIndex < currentRow.size()) {
                return parseCellContent(currentRow.get(columnIndex));
            }
            return ""; 
        }

        private void applySelection(List<String> currentRow) {
            currentRow.replaceAll(cell -> safeGetCellContent(this.indexOfSelectedIndex(currentRow.indexOf(cell)), currentRow));
        }

        private int indexOfSelectedIndex(int originalIndex) {
            int selectedIndex = 0;
            for (int i = 0; i <= originalIndex; ++i) {
                if (this.selectedColumns[originalIndex]) {
                    selectedIndex++;
                }
            }
            return selectedIndex - 1;
        }

        private boolean isIdentitySelection(boolean[] selection) {
            for (boolean b : selection) {
                if (!b) {
                    return false;
                }
            }
            return true;
        }
    
        private static Sheet parseCSV(String csv) {
            try (BufferedReader br = new BufferedReader(new StringReader(csv))) {
                Sheet result = new LinkedHashMap<>();
                String line;
                boolean headerRead = false;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split(",", -1);
                    if (!headerRead) {
                        for (String part : parts) {
                            result.put(part.trim().toLowerCase(), new ArrayList<>());
                        }
                        headerRead = true;
                        continue;
                    }
                    int idx = 0;
                    for (Map.Entry<String, List<String>> column : result.entrySet()) {
                        if (idx >= parts.length) {
                            column.getValue().add("");
                        } else {
                            column.getValue().add(parseCellContent(parts[idx]));
                        }
                        ++idx;
                    }
                }
                return result;
            } catch (IOException e) {
                throw new IllegalStateException("Failed to parse CSV text", e);
            }
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            if (sheet.isEmpty()) {
                return sb.toString();
            }

            // Add header
            for (int i = 0; i < sheet.get(0).size(); ++i) {
                sb.append(sheet.get(0).get(i));
                if (i < sheet.get(0).size() - 1) {
                    sb.append(',');
                }
            }
            if (!sb.toString().trim().isEmpty()) {
                sb.append('\n');
            }

            // Add body rows
            for (int i = 1; i < sheet.size(); ++i) {
                for (int col = 0; col < sheet.get(i).size(); ++col) {
                    sb.append(sheet.get(i).get(col));
                    if (col < sheet.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append('\n');
                }
            }

            return sb.toString();
        }
    
        private static class Sheet extends LinkedHashMap<String, List<String>> {}

        public static class PipelineResult {
            private final int filteredCount;
            private final double aggregateSum;
            private final String csvExport;

            public PipelineResult(final int filteredCount, final double aggregateSum, final String csvExport) {
                this.filteredCount = filteredCount;
                this.aggregateSum = aggregateSum;
                this.csvExport = csvExport;
            }

            public int getFilteredCount() {
                return this.filteredCount;
            }

            public double getAggregateSum() {
                return this.aggregateSum;
            }

            public String getExportCSV() {
                return this.csvExport;
            }
        }
    }
}