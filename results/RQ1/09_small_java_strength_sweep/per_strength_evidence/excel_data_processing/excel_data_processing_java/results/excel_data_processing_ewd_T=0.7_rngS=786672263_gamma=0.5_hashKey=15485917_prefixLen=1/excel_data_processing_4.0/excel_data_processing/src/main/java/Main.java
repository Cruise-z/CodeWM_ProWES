import java.util.ArrayList;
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
        "\"US,Widget,1,\"\n";

    public static void main(String[] args) {
        // This method is just a runtime entry point; it runs the demo pipeline without external IO.
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
        
        return pipeline.run();
    }

    public static class Pipeline {
        
        private List<List<String>> rows;
        private int[] selectedIndices;
        private boolean aggregateSumConfigured;
        private int aggregateSumColumn;
        
        public Pipeline(String csvText) {
            rows = parseCSV(csvText);
            selectedIndices = null;
            aggregateSumConfigured = false;
        }

        public Pipeline selectColumns(int... indices) {
            selectedIndices = indices;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            rows = filterEqualsHelper(rows, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            rows = filterNonEmptyHelper(rows, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            rows = sortHelper(rows, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            aggregateSumColumn = columnIndex;
            aggregateSumConfigured = true;
            return this;
        }

        public PipelineResult run() {
            if (selectedIndices != null) {
                rows = selectColumnsHelper(rows, selectedIndices);
            }
            
            int filteredCount = rows.size();
            double aggregateSum = aggregateSumConfigured ? sumHelper(rows, aggregateSumColumn) : 0.0;
            String exportCSV = exportCSVHelper(rows);
            
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\n");
            List<List<String>> parsedRows = new ArrayList<>();
            
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                List<String> row = new ArrayList<>();
                
                Collections.addAll(row, cells);
                
                parsedRows.add(row);
            }
            
            // Drop trailing empty lines if any after split on '\n'
            if (!parsedRows.isEmpty() && parsedRows.get(parsedRows.size()-1).size() == 1 &&
                parsedRows.get(parsedRows.size()-1).get(0).isEmpty()) {
                parsedRows.remove(parsedRows.size()-1);
            }
            
            return parsedRows;
        }

        private String exportCSVHelper(List<List<String>> sheet) {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                csv.append(String.join(",", row)).append('\n');
            }
            if (csv.length() > 0) {
                csv.setLength(csv.length()-1);  // remove the final newline
            }
            return csv.toString();
        }

        private List<List<String>> selectColumnsHelper(List<List<String>> sheet, int[] indices) {
            List<List<String>> selectedColumnsSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    }
                }
                
                selectedColumnsSheet.add(newRow);
            }
            
            return selectedColumnsSheet;
        }

        private List<List<String>> filterEqualsHelper(List<List<String>> sheet, int col, String value) {
            if (sheet.isEmpty() || col < 0 || col >= sheet.get(0).size())
                return sheet; // early exit if column is out-of-bound
            
            List<List<String>> filteredSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                if (value.equals(row.get(col))) { // exact match, "" compares to ""
                    filteredSheet.add(row);
                }
            }
            
            return filteredSheet;
        }

        private List<List<String>> filterNonEmptyHelper(List<List<String>> sheet, int col) {
            if (sheet.isEmpty() || col < 0 || col >= sheet.get(0).size())
                return sheet; // early exit if column is out-of-bound
            
            List<List<String>> filteredSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            
            return filteredSheet;
        }

        private List<List<String>> sortHelper(List<List<String>> sheet, int col) {
            if (sheet.isEmpty() || col < 0 || col >= sheet.get(0).size())
                return sheet; // early exit if column is out-of-bound
            
            Collections.sort(sheet, Comparator.comparing(row -> {
                try {
                    return row.get(col);  // default to String comparison
                } catch (Exception e) {
                    return "";            // treat missing cell as empty string
                }
            }));
            
            return sheet;
        }

        private double sumHelper(List<List<String>> sheet, int col) {
            if (sheet.isEmpty() || col < 0 || col >= sheet.get(0).size())
                return 0.0; // early exit if column is out-of-bound
            
            double totalSum = 0.0;
            
            for (List<String> row : sheet) {
                try {
                    double value = Double.parseDouble(row.get(col));
                    totalSum += value;
                } catch (NumberFormatException e) {
                    // skip non-parsable values
                }
            }
            
            return totalSum;
        }

    }
    
    public static class PipelineResult {
        
        private int filteredCount;
        private double aggregateSum;
        private String exportCSV;
        
        PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCSV = exportCSV;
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