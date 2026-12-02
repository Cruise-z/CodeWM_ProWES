import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {

    private static final String demoCsvFixture = 
        "region,product,qty,price\n" +
        "US,Widget,3,9.99\n" +
        "EU,Widget,2,8.50\n" +
        "US,Gadget,,12.00\n" +
        "US,Widget,foo,7.25\n" +
        "APAC,Widget,5,8.00\n" +
        "US,Widget,1,";

    public static void main(String[] args) {
        // Run the demo pipeline
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        Pipeline pipeline = new Pipeline(demoCsvFixture);
        PipelineResult result = pipeline
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();

        return result;
    }

    static class Pipeline {
        private final String csvText;
        private final List<List<String>> parsedCsv;
        private boolean hasSelectedColumns = false;
        private boolean hasSorted = false;
        private boolean hasAggregated = false;
        private double aggregatedSum;
        private int[] selectedColumns;

        public Pipeline(String csvText) {
            this.csvText = csvText;
            this.parsedCsv = parseCSV(csvText);
            this.hasSelectedColumns = false;
            this.hasSorted = false;
            this.hasAggregated = false;
            this.aggregatedSum = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = indices;
            this.hasSelectedColumns = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (selectedColumns == null) {
                throw new IllegalStateException("Columns must be selected before applying filters");
            }

            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : parsedCsv) {
                try {
                    if (row.get(selectedColumns[columnIndex]).equals(value)) {
                        filteredRows.add(row);
                    }
                } catch (IndexOutOfBoundsException e) {
                    // Ignore out-of-range indices safely
                }
            }

            this.parsedCsv.retainAll(filteredRows);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (selectedColumns == null) {
                throw new IllegalStateException("Columns must be selected before applying filters");
            }

            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : parsedCsv) {
                try {
                    if (!row.get(selectedColumns[columnIndex]).isEmpty()) {
                        filteredRows.add(row);
                    }
                } catch (IndexOutOfBoundsException e) {
                    // Ignore out-of-range indices safely
                }
            }

            this.parsedCsv.retainAll(filteredRows);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (selectedColumns == null) {
                throw new IllegalStateException("Columns must be selected before sorting");
            }

            Collections.sort(parsedCsv, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> row1, List<String> row2) {
                    String cell1 = "";
                    String cell2 = "";

                    if (selectedColumns[columnIndex] < row1.size()) {
                        cell1 = row1.get(selectedColumns[columnIndex]);
                    }

                    if (selectedColumns[columnIndex] < row2.size()) {
                        cell2 = row2.get(selectedColumns[columnIndex]);
                    }

                    return cell1.compareTo(cell2);
                }
            });

            this.hasSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (selectedColumns == null) {
                throw new IllegalStateException("Columns must be selected before aggregation");
            }

            double sum = 0;
            for (List<String> row : parsedCsv) {
                try {
                    String cellValue = row.get(selectedColumns[columnIndex]);
                    if (cellValue != null && !cellValue.isEmpty()) {
                        try {
                            sum += Double.parseDouble(cellValue);
                        } catch (NumberFormatException e) {
                            // Ignore non-parseable values
                        }
                    }
                } catch (IndexOutOfBoundsException e) {
                    // Ignore out-of-range indices safely
                }
            }

            this.hasAggregated = true;
            this.aggregatedSum = sum;
            return this;
        }

        public PipelineResult run() {
            if (selectedColumns == null) {
                throw new IllegalStateException("Columns must be selected before running the pipeline");
            }

            if (parsedCsv.isEmpty() || selectedColumns.length == 0) {
                return new PipelineResult(new ArrayList<>(), 0.0);
            }

            List<String> selectedRowValues = new ArrayList<>();

            for (List<String> row : parsedCsv) {
                List<String> selectedRow = new ArrayList<>();
                for (int colIndex : selectedColumns) {
                    if (row.size() > colIndex) {
                        selectedRow.add(row.get(colIndex));
                    } else {
                        selectedRow.add("");
                    }
                }
                selectedRowValues.add(String.join(",", selectedRow));
            }

            String csvSnapshot = String.join("\n", selectedRowValues);
            int filteredCount = selectedRowValues.size();

            return new PipelineResult(selectedRowValues, hasAggregated ? aggregatedSum : 0);
        }

        private static List<List<String>> parseCSV(String csvText) {
            List<List<String>> csvList = new ArrayList<>();

            String[] lines = csvText.split("\\r?\\n");

            if (lines.length > 0) {
                for (int i = 0; i < lines.length; i++) {
                    if (lines[i].isEmpty() && i == lines.length - 1) {
                        continue;
                    }

                    String[] parts = lines[i].split(",");
                    csvList.add(new ArrayList<>(Arrays.asList(parts)));
                }
            }

            return csvList;
        }
    }

    static class PipelineResult {

        private final List<String> rowsSnapshot;
        private final double aggregatedSum;

        public PipelineResult(List<String> rowsSnapshot, double aggregatedSum) {
            this.rowsSnapshot = new ArrayList<>(rowsSnapshot);
            this.aggregatedSum = aggregatedSum;
        }

        public int getFilteredCount() {
            return rowsSnapshot.size();
        }

        public double getAggregateSum() {
            return aggregatedSum;
        }

        public String getExportCSV() {
            return String.join("\n", rowsSnapshot);
        }
    }
}