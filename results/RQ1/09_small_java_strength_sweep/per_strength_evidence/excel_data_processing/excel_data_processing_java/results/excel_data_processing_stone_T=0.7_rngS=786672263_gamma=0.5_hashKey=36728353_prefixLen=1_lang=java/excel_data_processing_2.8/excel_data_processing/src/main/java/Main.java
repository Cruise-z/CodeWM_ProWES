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
        private List<List<String>> sheet;
        private boolean aggregateSumConfigured;
        private int aggregateSumColumnIndex;

        public Pipeline(String csvText) {
            this.sheet = parseCSV(csvText);
            this.aggregateSumConfigured = false;
            this.aggregateSumColumnIndex = -1;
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
            this.sheet = selectedColumns;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(columnIndex).isEmpty()) {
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
                    return o1.get(columnIndex).compareTo(o2.get(columnIndex));
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateSumConfigured = true;
            this.aggregateSumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            int filteredCount = sheet.size();
            double aggregateSum = 0.0;
            if (aggregateSumConfigured) {
                for (List<String> row : sheet) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(aggregateSumColumnIndex));
                    } catch (NumberFormatException ignored) {
                        // Ignore non-parseable values
                    }
                }
            }
            String exportCSV = exportCSV(this.sheet);
            return new PipelineResult(filteredCount, aggregateSum, exportCSV);
        }

        private List<List<String>> parseCSV(String csv) {
            List<List<String>> sheet = new ArrayList<>();
            String[] lines = csv.split("\r?\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    sheet.add(Arrays.asList(line.split(",")));
                }
            }
            return sheet;
        }

        private String exportCSV(List<List<String>> sheet) {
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
}