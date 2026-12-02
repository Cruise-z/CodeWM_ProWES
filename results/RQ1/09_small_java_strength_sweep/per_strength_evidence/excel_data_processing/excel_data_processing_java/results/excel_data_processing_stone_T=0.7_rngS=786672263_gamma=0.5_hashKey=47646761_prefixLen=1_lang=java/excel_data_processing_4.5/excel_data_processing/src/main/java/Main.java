import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        return pipeline.selectColumns(0, 1, 2)
                       .filterEquals(0, "US")
                       .filterEquals(1, "Widget")
                       .filterNonEmpty(2)
                       .sortBy(2)
                       .aggregateSum(2)
                       .run();
    }

    public static class Pipeline {

        private final List<List<String>> data;
        private final List<Integer> selectedIndices = new ArrayList<>();
        private final List<Integer> filterEqualsColumns = new ArrayList<>();
        private final String filterEqualsValue = null;
        private final List<Integer> filterNonEmptyColumns = new ArrayList<>();
        private Integer sortByColumn = null;
        private Integer sumColumn = null;

        public Pipeline(String csvText) {
            this.data = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            Collections.addAll(selectedIndices, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            filterEqualsColumns.add(columnIndex);
            // Store only last value since we are assuming one active filterEquals condition
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            filterNonEmptyColumns.add(columnIndex);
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
            List<List<String>> filteredData = applySelectionsAndFilters(data);
            
            if (sortByColumn != null) {
                filteredData.sort(new RowComparator(sortByColumn));
            }

            double aggregateSum = 0.0;
            if (sumColumn != null) {
                for (List<String> row : filteredData) {
                    try {
                        double cellValue = Double.parseDouble(row.get(sumColumn));
                        aggregateSum += cellValue;
                    } catch (NumberFormatException ignored) {}
                }
            }

            return new PipelineResult(filteredData.size(), aggregateSum, exportCSV(filteredData));
        }

        private static class RowComparator implements Comparator<List<String>> {
            private final int columnIndex;

            public RowComparator(int columnIndex) {
                this.columnIndex = columnIndex;
            }

            @Override
            public int compare(List<String> r1, List<String> r2) {
                String cell1 = r1.getOrDefault(columnIndex, "");
                String cell2 = r2.getOrDefault(columnIndex, "");
                return cell1.compareTo(cell2);
            }
        }

        private static class RowFilter implements Predicate<List<String>> {
            private final List<Integer> filterEqualsColumns;
            private final String filterEqualsValue;
            private final List<Integer> filterNonEmptyColumns;

            public RowFilter(
                    List<Integer> filterEqualsColumns, 
                    String filterEqualsValue, 
                    List<Integer> filterNonEmptyColumns) {
                this.filterEqualsColumns = filterEqualsColumns;
                this.filterEqualsValue = filterEqualsValue;
                this.filterNonEmptyColumns = filterNonEmptyColumns;
            }

            @Override
            public boolean apply(List<String> row) {
                for (int col : filterEqualsColumns) {
                    if (!row.getOrDefault(col, "").equals(filterEqualsValue)) {
                        return false;
                    }
                }
                for (int col : filterNonEmptyColumns) {
                    if (row.getOrDefault(col, "").isEmpty()) {
                        return false;
                    }
                }
                return true;
            }
        }

        private interface Predicate<T> {
            boolean apply(T row);
        }

        private List<List<String>> applySelectionsAndFilters(List<List<String>> rows) {
            Iterator<List<String>> rowIterator = rows.iterator();
            if (rowIterator.hasNext()){
                rowIterator.next(); // skip headers
            }

            if (!selectedIndices.isEmpty()) {
                for (int i = rows.size() - 1; i >= 0; i--) {
                    List<String> newRow = new ArrayList<>();
                    for (int idx : selectedIndices) {
                        if (idx < rows.get(i).size()) {
                            newRow.add(rows.get(i).get(idx));
                        } else {
                            newRow.add("");
                        }
                    }
                    rows.set(i, newRow);
                }
            }

            if (!(filterNonEmptyColumns.isEmpty() && filterEqualsColumns.isEmpty())) {
                for (int i = rows.size() - 1; i >= 0; i--) {
                    if(!new RowFilter(filterEqualsColumns, filterEqualsValue, filterNonEmptyColumns).apply(rows.get(i))) {
                        rows.remove((int)i);
                    }
                }
            }

            return new ArrayList<>(rows);
        }

        private static List<List<String>> parseCSV(String csvText) {
            try (BufferedReader br = new BufferedReader(new StringReader(csvText))) {
                List<List<String>> data = new ArrayList<>();
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split(",", -1);
                    data.add(List.of(parts.clone()));
                }
                return data;
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to parse CSV text", e);
            }
        }

        private static String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); ++i) {
                for (int j = 0; j < sheet.get(i).size(); ++j) {
                    sb.append(sheet.get(i).get(j));
                    if (j < sheet.get(i).size() - 1) {
                        sb.append(',');
                    }
                }
                if (i < sheet.size() - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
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