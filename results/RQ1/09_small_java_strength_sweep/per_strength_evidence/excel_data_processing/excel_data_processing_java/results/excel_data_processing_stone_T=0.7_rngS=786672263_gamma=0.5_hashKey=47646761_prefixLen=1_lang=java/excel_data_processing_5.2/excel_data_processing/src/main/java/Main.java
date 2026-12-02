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
        private final Integer sortByCol = null;
        private final Integer sumCol = null;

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
                this.sortByCol = columnIndex;
            }
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (columnIndex >= 0 && columnIndex < selectedColumns.length) {
                this.sumCol = columnIndex;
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
            if (sortByCol != null) {
                filteredSheet.sort(Comparator.comparing(row -> row.get(sortByCol)));
            }
            
            // Calculate aggregation
            double aggregateSum = 0.0;
            if (sumCol != null) {
                for (List<String> row : filteredSheet) {
                    try {
                        double parsed = Double.parseDouble(row.get(sumCol).trim());
                        if (!row.get(sumCol).trim().isEmpty()) {
                            aggregateSum += parsed;
                        }
                    } catch (NumberFormatException ignored) {
                        // Ignore non-parseable values
                    }
                }
            }
            
            // Prepare result
            StringBuilder exportCSV = new StringBuilder();
            for (int i = 0; i < sheet.get(0).size(); i++) {
                if (selectedColumns[i]) {
                    if (exportCSV.length() > 0) {
                        exportCSV.append(',');
                    }
                    exportCSV.append(sheet.get(0).get(i));
                }
            }
            exportCSV.append('\n');
            for (List<String> row : filteredSheet) {
                Iterator<String> it = row.iterator();
                for (int i = 0; i < sheet.get(0).size(); i++) {
                    if (selectedColumns[i] && it.hasNext()) {
                        if (exportCSV.charAt(exportCSV.length() - 1) != '\n') {
                            exportCSV.append(',');
                        }
                        exportCSV.append(it.next());
                    }
                }
                exportCSV.append('\n');
            }
            if (exportCSV.charAt(exportCSV.length() - 1) == '\n') {
                exportCSV.deleteCharAt(exportCSV.length() - 1);
            }
            
            return new PipelineResult(filteredSheet.size(), aggregateSum, exportCSV.toString());
        }

        private List<List<String>> parseCSV(String csvText) {
            try (BufferedReader br = new BufferedReader(new StringReader(csvText.replace("\r\n", "\n")))) {
                String line;
                List<List<String>> sheet = new ArrayList<>();
                while ((line = br.readLine()) != null) {
                    String[] split = line.split(",");
                    List<String> trimmedList = new ArrayList<>();
                    for (String str : split) {
                        trimmedList.add(str.trim());
                    }
                    sheet.add(trimmedList);
                    if (split.length > 0 && "".equals(split[0].trim())) {
                        break;
                    }
                }
                return new ArrayList<>(removeTrailingEmtpyRows(sheet));
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed parsing the CSV text", e);
            }
        }

        private void removeTrailingEmtpyRows(List<List<String>> sheet) {
            int numRows = sheet.size();
            for (int i = sheet.size() - 1; i >= 0; i--) {
                List<String> lastRow = sheet.get(i);
                if (lastRow.stream().allMatch(str -> "".equals(str.trim()))) {
                    numRows--;
                } else {
                    break;
                }
            }
            if (numRows < sheet.size()) {
                return new ArrayList<>(sheet.subList(0, numRows));
            } else {
                return new ArrayList<>(sheet);
            }
        }

        private List<List<String>> applyFilters(List<List<String>> filteredSheet) {
            for (int col : filterEqualsColumns) {
                filteredSheet.removeIf(row -> !row.get(col).equals(filterEqualsValue));
            }
            for (int col : filterNonEmptyColumns) {
                filteredSheet.removeIf(row -> "".equals(row.get(col).trim()));
            }
            return filteredSheet;
        }

        private List<List<String>> selectColumns(List<List<String>> filteredSheet) {
            for (int i = 0; i < filteredSheet.size(); i++) {
                filteredSheet.set(i, filterColumns(filteredSheet.get(i)));
            }
            return filteredSheet;
        }

        private List<String> filterColumns(List<String> cols) {
            Map<Integer, String> indexMap = new LinkedHashMap<>();
            for (int i = 0; i < cols.size(); i++) {
                if (selectedColumns[i]) {
                    indexMap.put(i, cols.get(i));
                }
            }
            return new ArrayList<>(indexMap.values());
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String csvExport;

        public PipelineResult(int filteredCount, double aggregateSum, String csvExport) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.csvExport = csvExport;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return csvExport;
        }
    }
}