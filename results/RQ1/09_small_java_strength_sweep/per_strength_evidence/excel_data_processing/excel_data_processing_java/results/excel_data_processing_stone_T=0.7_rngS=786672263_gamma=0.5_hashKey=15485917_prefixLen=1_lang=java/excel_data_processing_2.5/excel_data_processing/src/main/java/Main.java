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
                if (columnIndex >= 0 && columnIndex < row.size() && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }
            this.sheet = filteredRows;
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size() && !row.get(columnIndex).isEmpty()) {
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
                    if (columnIndex >= 0 && columnIndex < o1.size() && columnIndex < o2.size()) {
                        return o1.get(columnIndex).compareTo(o2.get(columnIndex));
                    }
                    return 0;
                }
            });
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.sumColumnIndex = columnIndex;
            this.aggregateSum = 0.0;
            for (List<String> row : sheet) {
                if (columnIndex >= 0 && columnIndex < row.size()) {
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
            List<List<String>> parsedSheet = new ArrayList<>();
            for (String line : lines) {
                String[] cells = line.split(",", -1);
                List<String> row = new ArrayList<>();
                Collections.addAll(row, cells);
                parsedSheet.add(row);
            }
            if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
                parsedSheet.remove(parsedSheet.size() - 1);
            }
            return parsedSheet;
        }

        private String exportCSV() {
            StringBuilder csvBuilder = new StringBuilder();
            for (List<String> row : sheet) {
                for (int i = 0; i < row.size(); i++) {
                    csvBuilder.append(row.get(i));
                    if (i < row.size() - 1) {
                        csvBuilder.append(",");
                    }
                }
                csvBuilder.append("\n");
            }
            if (csvBuilder.length() > 0) {
                csvBuilder.deleteCharAt(csvBuilder.length() - 1);
            }
            return csvBuilder.toString();
        }

        public class PipelineResult {
            public int getFilteredCount() {
                return sheet.size();
            }

            public double getAggregateSum() {
                return sumColumnIndex != null ? aggregateSum : 0.0;
            }

            public String getExportCSV() {
                return exportCSV();
            }
        }
    }
}