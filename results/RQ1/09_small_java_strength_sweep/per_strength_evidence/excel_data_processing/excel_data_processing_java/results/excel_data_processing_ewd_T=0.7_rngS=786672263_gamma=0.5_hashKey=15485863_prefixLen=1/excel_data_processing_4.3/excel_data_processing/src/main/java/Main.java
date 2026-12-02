import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        final String demoCsv = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsv)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class PipelineResult {
        private final List<String> rows;
        private final int filteredCount;
        private final double aggregateSum;

        PipelineResult(List<String> rows, int filteredCount, double aggregateSum) {
            this.rows = rows;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return String.join("\n", rows);
        }
    }

    public static class Pipeline {
        private final List<String> headers;
        private List<String> dataRows;
        private int[] selectedIndices;
        private int? aggregateCol;
        private double aggregateSum;

        Pipeline(String csvText) {
            List<String> lines = Arrays.asList(csvText.split("(?:\\r?\\n)+"));
            headers = splitRow(lines.get(0));
            dataRows = lines.subList(1, lines.size());
            selectedIndices = null;
            aggregateCol = null;
            aggregateSum = 0.0;
        }

        Pipeline selectColumns(int... indices) {
            selectedIndices = indices;
            return this;
        }

        Pipeline filterEquals(int columnIndex, String value) {
            applyColumnSelection();
            for (int i = dataRows.size() - 1; i >= 0; i--) {
                if (!getCell(dataRows.get(i), columnIndex).equals(value)) {
                    dataRows.remove((int) i);
                }
            }
            return this;
        }

        Pipeline filterNonEmpty(int columnIndex) {
            applyColumnSelection();
            for (int i = dataRows.size() - 1; i >= 0; i--) {
                if (getCell(dataRows.get(i), columnIndex).isEmpty()) {
                    dataRows.remove((int) i);
                }
            }
            return this;
        }

        Pipeline sortBy(int columnIndex) {
            applyColumnSelection();
            Collections.sort(dataRows, Comparator.comparing(row -> getCell(row, columnIndex)));
            return this;
        }

        Pipeline aggregateSum(int columnIndex) {
            applyColumnSelection();
            double sum = 0.0;
            for (String row : dataRows) {
                try {
                    String cellValue = getCell(row, columnIndex);
                    if (!cellValue.isEmpty()) {
                        sum += NumberFormat.getInstance().parse(cellValue).doubleValue();
                    }
                } catch (ParseException ignore) {
                    // Ignore non-numeric values
                }
            }
            this.aggregateCol = columnIndex;
            this.aggregateSum = sum;
            return this;
        }

        PipelineResult run() {
            applyColumnSelection();
            int filteredCount = dataRows.size();
            double sum = (aggregateCol != null) ? aggregateSum : 0.0;
            List<String> result = new ArrayList<>();
            result.add(String.join(",", Arrays.stream(selectedIndices)
                                             .mapToObj(headers::get)
                                             .toArray(String[]::new)));
            for (int i = 0; i < filteredCount; i++) {
                String row = String.join(",", Arrays.stream(selectedIndices)
                                                   .mapToObj(idx -> splitRow(dataRows.get(i)).get(idx))
                                                   .toArray(String[]::new));
                result.add(row);
            }
            return new PipelineResult(result, filteredCount, sum);
        }

        private void applyColumnSelection() {
            if (selectedIndices == null) {
                selectedIndices = headers.stream()
                                        .mapToInt(indexOfHeader -> indexOfHeader)
                                        .toArray();
            } else {
                List<String> newRows = new ArrayList<>();
                for (String row : dataRows) {
                    List<String> newRow = splitRow(row);
                    List<String> filteredRow = new ArrayList<>();
                    for (int idx : selectedIndices) {
                        filteredRow.add((idx >= newRow.size()) ? "" : newRow.get(idx));
                    }
                    newRows.add(String.join(",", filteredRow.toArray()));
                }
                dataRows = newRows;
            }
        }

        private int indexOfHeader(String headerName) {
            for (int i = 0; i < headers.size(); i++) {
                if (headers.get(i).equals(headerName)) {
                    return i;
                }
            }
            throw new IllegalArgumentException("Header not found");
        }

        private String getCell(String row, int index) {
            List<String> rowData = splitRow(row);
            return (index < rowData.size()) ? rowData.get(index) : "";
        }

        private List<String> splitRow(String rowText) {
            List<String> result = new ArrayList<>();
            int startIdx = 0, endIdx;
            while ((endIdx = rowText.indexOf(',', startIdx)) >= 0 || startIdx < rowText.length()) {
                String cellData = (endIdx < 0) ? rowText.substring(startIdx) : rowText.substring(startIdx, endIdx).trim();
                cellData = cellData.replace("^,", "").replace(",$", "");
                if (cellData.equals("")) {
                    result.add("");
                } else {
                    result.add(cellData);
                }
                if (endIdx >= 0) {
                    startIdx = endIdx + 1;
                }
            }
            return result;
        }
    }
}