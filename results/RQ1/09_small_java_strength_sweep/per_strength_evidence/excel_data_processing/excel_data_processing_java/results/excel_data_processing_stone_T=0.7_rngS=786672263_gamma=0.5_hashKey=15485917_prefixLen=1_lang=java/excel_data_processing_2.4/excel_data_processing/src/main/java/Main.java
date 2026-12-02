import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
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

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private Integer sumColumnIndex = null;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> selectedRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        selectedRow.add(row.get(index));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedColumns.add(selectedRow);
            }
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    String val1 = (o1.size() > columnIndex) ? o1.get(columnIndex) : "";
                    String val2 = (o2.size() > columnIndex) ? o2.get(columnIndex) : "";
                    return val1.compareTo(val2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : sheet) {
                if (row.size() > columnIndex) {
                    try {
                        double value = Double.parseDouble(row.get(columnIndex));
                        this.aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return this;
        }

        public PipelineResult run() {
            return new PipelineResult();
        }

        private List<List<String>> parseCSV(String csvText) {
            String[] lines = csvText.split("\\r?\\n");
            List<List<String>> sheet = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                List<String> row = new ArrayList<>();
                for (String cell : cells) {
                    row.add(cell.trim());
                }
                sheet.add(row);
            }
            // Drop only trailing empty lines
            while (!sheet.isEmpty() && sheet.get(sheet.size() - 1).isEmpty()) {
                sheet.remove(sheet.size() - 1);
            }
            return sheet;
        }

        private String exportCSV() {
            StringBuilder csv = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    csv.append(row.get(i));
                    if (i < row.size() - 1) {
                        csv.append(",");
                    }
                }
                csv.append("\n");
            }
            // Remove the trailing newline
            if (csv.length() > 0) {
                csv.setLength(csv.length() - 1);
            }
            return csv.toString();
        }

        public class PipelineResult {
            public int getFilteredCount() {
                return sheet.size();
            }

            public double getAggregateSum() {
                return aggregateSum;
            }

            public String getExportCSV() {
                return exportCSV();
            }
        }
    }
}