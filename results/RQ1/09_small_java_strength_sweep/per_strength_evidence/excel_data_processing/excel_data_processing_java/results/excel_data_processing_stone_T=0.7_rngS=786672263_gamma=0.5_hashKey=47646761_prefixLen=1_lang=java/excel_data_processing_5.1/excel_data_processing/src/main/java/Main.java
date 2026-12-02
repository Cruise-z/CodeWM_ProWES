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
        private final String filterEqualsValue = null;
        private final List<Integer> filterNonEmptyColumns = new ArrayList<>();
        private final Integer sortByColumn = null;
        private final Integer sumColumn = null;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            selectedColumns = new boolean[sheet.get(0).size()];
            for (int i = 0; i < selectedColumns.length; i++) {
                selectedColumns[i] = true;
            }
        }

        public Pipeline selectColumns(int... indices) {
            for (int i = 0; i < selectedColumns.length; i++) {
                selectedColumns[i] = false;
            }
            for (int index : indices) {
                if (index >= 0 && index < selectedColumns.length) {
                    selectedColumns[index] = true;
                }
            }
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (columnIndex >= 0 && columnIndex < selectedColumns.length) {
                filterEqualsColumns.add(columnIndex);
                this.equalsValue = value;
            }
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < selectedColumns.length) {
                filterNonEmptyColumns.add(columnIndex);
            }
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < selectedColumns.length) {
                this.sortByColumn = columnIndex;
            }
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < selectedColumns.length) {
                this.sumColumn = columnIndex;
            }
            return this;
        }

        public PipelineResult run() {
            List<List<String>> filteredSheet = sheet.subList(1, sheet.size());
            
            // Apply column selection
            filteredSheet = selectColumns(filteredSheet);
            
            // Apply filtering
            filteredSheet = applyFilters(filteredSheet);
            
            // Apply sorting
            if (sortByColumn != null) {
                filteredSheet.sort(Comparator.comparing(row -> row.get(sortByColumn)));
            }
            
            // Calculate aggregation
            double aggregateSum = 0.0;
            if (sumColumn != null) {
                for (List<String> row : filteredSheet) {
                    try {
                        double parsed = Double.parseDouble(row.get(sumColumn));
                        aggregateSum += parsed;
                    } catch (NumberFormatException ignored) {}
                }
            }
            
            // Prepare result
            String csvResult = exportCSV(filteredSheet);
            
            return new PipelineResult(csvResult, filteredSheet.size(), aggregateSum);
        }

        private List<List<String>> parseCSV(String csvText) {
            try (BufferedReader br = new BufferedReader(new StringReader(csvText))) {
                List<List<String>> sheet = new ArrayList<>();
                String line;
                while ((line = br.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        List<String> cells = List.of(line.split(",", -1));
                        sheet.add(cells);
                    }
                }
                return sheet;
            } catch (IOException e) {
                throw new IllegalStateException("Failed to parse CSV text", e);
            }
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                for (int j = 0; j < sheet.get(0).size(); j++) {
                    sb.append(sheet.get(i).get(j));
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

        private List<List<String>> applyFilters(List<List<String>> sheet) {
            Iterator<List<String>> rowIterator = sheet.iterator();
            while (rowIterator.hasNext()) {
                List<String> row = rowIterator.next();

                for (Integer columnIndex : filterEqualsColumns) {
                    if (!row.get(columnIndex).equals(filterEqualsValue)) {
                        rowIterator.remove();
                        break;
                    }
                }

                for (Integer columnIndex : filterNonEmptyColumns) {
                    if (row.get(columnIndex).trim().isEmpty()) {
                        rowIterator.remove();
                        break;
                    }
                }
            }
            return sheet;
        }

        private List<List<String>> selectColumns(List<List<String>> sheet) {
            if (allColumnsSelected()) {
                return new ArrayList<>(sheet);  // Return a shallow copy
            }

            List<List<String>> selectedSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int i = 0; i < row.size(); i++) {
                    if (selectedColumns[i]) {
                        selectedRow.add(row.get(i));
                    }
                }
                selectedSheet.add(selectedRow);
            }
            return selectedSheet;
        }

        private boolean allColumnsSelected() {
            for (boolean b : selectedColumns) {
                if (!b) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class PipelineResult {

        private final int filteredCount;
        private final double aggregateSum;
        private final String csv;

        public PipelineResult(String csv, int filteredCount, double aggregateSum) {
            this.csv = csv;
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
            return csv;
        }
    }
}