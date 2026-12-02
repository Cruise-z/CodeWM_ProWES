import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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

    public static PipelineResult demoPipeline() {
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
        private List<List<String>> sheet;
        private boolean sumConfigured;
        private int sumColumnIndex;
        private double aggregateSum;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
            sumConfigured = false;
            sumColumnIndex = -1;
            aggregateSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            List<List<String>> selectedColumns = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index >= 0 && index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                selectedColumns.add(newRow);
            }
            sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }
            sheet = filteredRows;
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            Collections.sort(sheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    String val1 = o1.size() > columnIndex ? o1.get(columnIndex) : "";
                    String val2 = o2.size() > columnIndex ? o2.get(columnIndex) : "";
                    return val1.compareTo(val2);
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            aggregateSum = 0.0;
            for (List<String> row : sheet) {
                if (row.size() > columnIndex) {
                    try {
                        double value = Double.parseDouble(row.get(columnIndex));
                        aggregateSum += value;
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            return this;
        }

        public PipelineResult run() {
            List<List<String>> snapshot = new ArrayList<>(sheet);
            int filteredCount = snapshot.size();
            double sum = sumConfigured ? aggregateSum : 0.0;
            String exportCsv = exportCSV(snapshot);
            return new PipelineResult(filteredCount, sum, exportCsv);
        }
    }

    public static class PipelineResult {
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCSV;

        public PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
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

    private static List<List<String>> parseCSV(String csv) {
        List<List<String>> sheet = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] cells = line.split(",", -1);
                sheet.add(Arrays.asList(cells));
            }
        }
        return sheet;
    }

    private static String exportCSV(List<List<String>> sheet) {
        StringBuilder csvBuilder = new StringBuilder();
        for (int i = 0; i < sheet.size(); i++) {
            List<String> row = sheet.get(i);
            for (int j = 0; j < row.size(); j++) {
                csvBuilder.append(row.get(j));
                if (j < row.size() - 1) {
                    csvBuilder.append(",");
                }
            }
            if (i < sheet.size() - 1) {
                csvBuilder.append("\n");
            }
        }
        return csvBuilder.toString();
    }
}