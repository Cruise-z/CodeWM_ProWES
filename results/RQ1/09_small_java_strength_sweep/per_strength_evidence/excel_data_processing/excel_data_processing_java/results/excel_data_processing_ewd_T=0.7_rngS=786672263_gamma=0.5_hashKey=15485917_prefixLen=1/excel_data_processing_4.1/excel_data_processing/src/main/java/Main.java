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
            double aggregateSum = 0.0;
            if (aggregateSumConfigured) {
                aggregateSum = sumHelper(rows, aggregateSumColumn);
            }
            
            String exportCSV = exportHelper(rows);
            
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.trim().split("\n");
            List<List<String>> parsedRows = new ArrayList<>();
            
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                List<String> row = List.of(cells);
                parsedRows.add(row);
            }
            
            // Drop only trailing empty lines, which are handled during trimming.
            
            return parsedRows;
        }

        private String exportHelper(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (List<String> row : sheet) {
                boolean firstCell = true;
                for (String cell : row) {
                    if (!firstCell) {
                        sb.append(",");
                    }
                    firstCell = false;
                    sb.append(cell);
                }
                sb.append("\n");
            }
            if (!sheet.isEmpty() && sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            return sb.toString();
        }

        private List<List<String>> selectColumnsHelper(List<List<String>> sheet, int[] indices) {
            if (indices == null || indices.length == 0) {
                return sheet; // No columns to select, keep as is.
            }
            
            List<List<String>> selectedColumnsSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        throw new IndexOutOfBoundsException("Selected column index out of bounds: " + index);
                    }
                }
                
                selectedColumnsSheet.add(newRow);
            }
            
            return selectedColumnsSheet;
        }

        private List<List<String>> filterEqualsHelper(List<List<String>> sheet, int col, String value) {
            if (sheet == null || col < 0) {
                return sheet; // No rows to filter or invalid column index.
            }
            
            String safeValue = (value == null ? "" : value);
            
            List<List<String>> filteredSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                if (safeColumnValue(row, col).equals(safeValue)) {
                    filteredSheet.add(row);
                }
            }
            
            return filteredSheet;
        }

        private List<List<String>> filterNonEmptyHelper(List<List<String>> sheet, int col) {
            if (sheet == null || col < 0) {
                return sheet; // No rows to filter or invalid column index.
            }
            
            List<List<String>> filteredSheet = new ArrayList<>();
            
            for (List<String> row : sheet) {
                if (!safeColumnValue(row, col).isEmpty()) {
                    filteredSheet.add(row);
                }
            }
            
            return filteredSheet;
        }

        private String safeColumnValue(List<String> row, int col) {
            if (col < 0 || col >= row.size()) {
                return "";
            }
            String cellValue = row.get(col);
            return (cellValue == null ? "" : cellValue);
        }

        private List<List<String>> sortHelper(List<List<String>> sheet, int col) {
            if (sheet == null || col < 0) {
                return sheet; // No rows to sort or invalid column index.
            }
            
            Collections.sort(sheet, Comparator.comparing(row -> safeColumnValue(row, col)));
            return sheet;
        }

        private double sumHelper(List<List<String>> sheet, int col) {
            if (!aggregateSumConfigured || col < 0) {
                return 0.0; // Aggregation not configured or invalid column index.
            }
            
            double totalSum = 0.0;
            
            for (List<String> row : sheet) {
                try {
                    String cellValue = safeColumnValue(row, col);
                    if (!cellValue.isEmpty()) {
                        double numericCellValue = Double.parseDouble(cellValue);
                        totalSum += numericCellValue;
                    }
                } catch (NumberFormatException e) {
                    // Ignore non-parseable values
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