import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final String demoCsvFixture = 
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

    public static class Pipeline {
        
        private List<List<String>> rows;
        private boolean sumConfigured;
        private int sumColumnIndex;

        public Pipeline(String csvText) {
            this.rows = parseCSV(csvText);
            this.sumConfigured = false;
        }

        public Pipeline selectColumns(int... indices) {
            List<Integer> indicesList = Arrays.asList(indices);
            List<List<String>> selectedRows = new ArrayList<>();
            
            for (List<String> row : rows) {
                List<String> newRow = new ArrayList<>();
                for (int index : indicesList) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedRows.add(newRow);
            }
            
            this.rows = selectedRows;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            
            this.rows = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            
            for (List<String> row : rows) {
                if (columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            
            this.rows = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(rows, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    String val1 = (columnIndex >= 0 && columnIndex < o1.size()) ? o1.get(columnIndex) : "";
                    String val2 = (columnIndex >= 0 && columnIndex < o2.size()) ? o2.get(columnIndex) : "";
                    return val1.compareTo(val2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            this.sumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = this.rows.size();
            double aggregateSum = 0.0;
            
            if (sumConfigured) {
                for (List<String> row : rows) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(sumColumnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            
            String exportCsv = exportCSV(this.rows);

            return new PipelineResult(filteredCount, aggregateSum, exportCsv);
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    if (j > 0) sb.append(",");
                    sb.append(row.get(j));
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            
            return sb.toString();
        }
        
        private List<List<String>> parseCSV(String csv) {
            List<List<String>> rows = new ArrayList<>();
            
            String[] rawRows = csv.split("\r?\n");
            for (String rawRow : rawRows) {
                if (!rawRow.isEmpty()) {
                    rows.add(Arrays.asList(rawRow.split(",")));
                }
            }
            
            return rows;
        }
    }

    public static class PipelineResult {
        
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCsv) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCsv = exportCsv;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCsv;
        }
    }
}