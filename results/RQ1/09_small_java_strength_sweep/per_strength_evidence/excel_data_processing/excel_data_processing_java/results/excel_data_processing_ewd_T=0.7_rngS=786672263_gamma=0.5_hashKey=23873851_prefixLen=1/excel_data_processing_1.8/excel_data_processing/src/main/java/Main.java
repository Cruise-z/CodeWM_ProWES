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
        demoPipeline();
    }

    public static Main.PipelineResult demoPipeline() {
        Main.Pipeline pipeline = new Main.Pipeline(demoCsvFixture);
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    static class Sheet {
        private final List<List<String>> rows;

        public Sheet(List<List<String>> rows) {
            this.rows = new ArrayList<>(rows);
        }

        public List<String> getRow(int index) {
            return rows.get(index);
        }

        public int getRowCount() {
            return rows.size();
        }

        public void addRow(List<String> row) {
            rows.add(row);
        }

        public void removeRow(int index) {
            rows.remove(index);
        }

        public void sort(Comparator<List<String>> comparator) {
            Collections.sort(rows, comparator);
        }

        public Sheet copy() {
            return new Sheet(new ArrayList<>(rows));
        }
    }

    static class Pipeline {
        private final Sheet sheet;
        private final List<Integer> selectedColumns = new ArrayList<>();
        private double aggregateSum = 0.0;
        private boolean sumConfigured = false;
        private int filterCount = 0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        public Main.Pipeline selectColumns(int... indices) {
            selectedColumns.clear();
            selectedColumns.addAll(Arrays.asList(indices));
            return this;
        }

        public Main.Pipeline filterEquals(int columnIndex, String value) {
            for (int i = sheet.getRowCount() - 1; i >= 0; i--) {
                List<String> row = sheet.getRow(i);
                if (row.size() > columnIndex && !value.equals(row.get(columnIndex))) {
                    sheet.removeRow(i);
                } else if (row.size() <= columnIndex) {
                    sheet.removeRow(i);
                }
            }
            filterCount = sheet.getRowCount();
            return this;
        }

        public Main.Pipeline filterNonEmpty(int columnIndex) {
            for (int i = sheet.getRowCount() - 1; i >= 0; i--) {
                List<String> row = sheet.getRow(i);
                if (row.size() <= columnIndex || row.get(columnIndex).isEmpty()) {
                    sheet.removeRow(i);
                }
            }
            filterCount = sheet.getRowCount();
            return this;
        }

        public Main.Pipeline sortBy(int columnIndex) {
            sheet.sort((r1, r2) -> {
                String s1 = r1.size() > columnIndex ? r1.get(columnIndex) : "";
                String s2 = r2.size() > columnIndex ? r2.get(columnIndex) : "";
                return s1.compareTo(s2);
            });
            return this;
        }

        public Main.Pipeline aggregateSum(int columnIndex) {
            aggregateSum = 0.0;
            for (List<String> row : sheet.rows) {
                if (row.size() > columnIndex) {
                    try {
                        aggregateSum += Double.parseDouble(row.get(columnIndex));
                    } catch (NumberFormatException e) {
                        // Ignore non-parseable values
                    }
                }
            }
            sumConfigured = true;
            return this;
        }

        public Main.PipelineResult run() {
            applyColumnSelection();
            return new Main.PipelineResult(filterCount, sumConfigured ? aggregateSum : 0.0, exportCSV(sheet));
        }

        private void applyColumnSelection() {
            if (!selectedColumns.isEmpty()) {
                for (int i = 0; i < sheet.getRowCount(); i++) {
                    List<String> row = sheet.getRow(i);
                    List<String> selectedRow = new ArrayList<>();
                    for (int colIndex : selectedColumns) {
                        if (row.size() > colIndex) {
                            selectedRow.add(row.get(colIndex));
                        } else {
                            selectedRow.add("");
                        }
                    }
                    sheet.getRow(i).clear();
                    sheet.getRow(i).addAll(selectedRow);
                }
            }
        }

        private Sheet parseCSV(String csvText) {
            List<List<String>> rows = new ArrayList<>();
            String[] lines = csvText.split("\r?\n");
            for (String line : lines) {
                if (line.isEmpty() && lines.length > 1 && line.equals(lines[lines.length - 1])) {
                    continue;
                }
                String[] cells = line.split(",", -1);
                rows.add(new ArrayList<>(Arrays.asList(cells)));
            }
            return new Sheet(rows);
        }

        private String exportCSV(Sheet sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.getRowCount(); i++) {
                List<String> row = sheet.getRow(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j < row.size() - 1) {
                        sb.append(",");
                    }
                }
                if (i < sheet.getRowCount() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    static class PipelineResult {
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