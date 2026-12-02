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
        private double aggregateValue;
        private int[] selectedColumns;

        public Pipeline(String csvText) {
            this.csvText = csvText;
            this.parsedCsv = parseCSV(csvText);
            this.hasSelectedColumns = false;
            this.hasSorted = false;
            this.hasAggregated = false;
            this.aggregateValue = 0.0;
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedColumns = indices;
            this.hasSelectedColumns = true;
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            if (hasSelectedColumns) {
                int actualIndex = Arrays.binarySearch(selectedColumns, columnIndex);
                if (actualIndex >= 0) columnIndex = actualIndex;
            }

            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : parsedCsv) {
                if (row.size() > columnIndex && row.get(columnIndex).equals(value)) {
                    filteredRows.add(row);
                }
            }

            this.parsedCsv.retainAll(filteredRows);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            if (hasSelectedColumns) {
                int actualIndex = Arrays.binarySearch(selectedColumns, columnIndex);
                if (actualIndex >= 0) columnIndex = actualIndex;
            }

            List<List<String>> filteredRows = new ArrayList<>();
            for (List<String> row : parsedCsv) {
                if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                    filteredRows.add(row);
                }
            }

            this.parsedCsv.retainAll(filteredRows);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            if (hasSelectedColumns) {
                int actualIndex = Arrays.binarySearch(selectedColumns, columnIndex);
                if (actualIndex >= 0) columnIndex = actualIndex;
            }

            Collections.sort(parsedCsv, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    String s1 = (o1.size() > columnIndex) ? o1.get(columnIndex) : "";
                    String s2 = (o2.size() > columnIndex) ? o2.get(columnIndex) : "";
                    return s1.compareTo(s2);
                }
            });

            this.hasSorted = true;
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            if (hasSelectedColumns) {
                int actualIndex = Arrays.binarySearch(selectedColumns, columnIndex);
                if (actualIndex >= 0) columnIndex = actualIndex;
            }

            this.aggregateValue = sumColumn(parsedCsv, columnIndex);

            this.hasAggregated = true;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> snapshot = new ArrayList<>();

            if (selectedColumns == null) {
                for (int i = 0; i < parsedCsv.size(); i++) {
                    List<String> rowCopy = new ArrayList<>(parsedCsv.get(i));
                    snapshot.add(rowCopy);
                }
            } else {
                for (int i = 0; i < parsedCsv.size(); i++) {
                    List<String> rowCopy = new ArrayList<>();
                    List<String> row = parsedCsv.get(i);
                    for (int colIndex : selectedColumns) {
                        if (row.size() > colIndex) {
                            rowCopy.add(row.get(colIndex));
                        } else {
                            rowCopy.add("");
                        }
                    }
                    snapshot.add(rowCopy);
                }
            }

            String csvSnapshot = exportCSV(snapshot);

            return new PipelineResult(
                    snapshot.size(),
                    hasAggregated ? aggregateValue : 0.0,
                    csvSnapshot
            );
        }

        private double sumColumn(List<List<String>> sheet, int columnIndex) {
            double sum = 0.0;
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                try {
                    if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
                        double value = Double.parseDouble(row.get(columnIndex));
                        sum += value;
                    }
                } catch (NumberFormatException e) {
                    // Ignore the non-parseable values
                }
            }

            return sum;
        }

        private static Sheet parseCSV(String csvText) {
            String[] lines = csvText.split("\r?\n");
            List<List<String>> parsedCsv = new ArrayList<>();

            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];
                List<String> row = Arrays.asList(line.split(",", -1));
                while (line.endsWith(",") && row.size() - 1 < i) {
                    row.add("");
                }
                parsedCsv.add(row);
            }

            if (parsedCsv.size() > 0 && parsedCsv.get(parsedCsv.size() - 1).size() == 0) {
                parsedCsv.remove(parsedCsv.size() - 1);
            }

            return new Sheet(parsedCsv);
        }

        private static String exportCSV(Sheet sheet) {
            List<List<String>> parsedCsv = sheet.getRows();

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < parsedCsv.size(); i++) {
                List<String> row = parsedCsv.get(i);
                for (int j = 0; j < row.size(); j++) {
                    sb.append(row.get(j));
                    if (j != row.size() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("\n");
            }

            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n') {
                sb.deleteCharAt(sb.length() - 1);
            }

            return sb.toString();
        }

        static class Sheet {
            private final List<List<String>> rows;

            public Sheet(List<List<String>> rows) {
                this.rows = rows;
            }

            public List<List<String>> getRows() {
                return new ArrayList<>(this.rows);
            }

            public int getRowCount() {
                return rows.size();
            }

            public int getColumnCount(int rowIndex) {
                return (rowIndex < rows.size()) ? rows.get(rowIndex).size() : 0;
            }

            public String getValueAt(int rowIndex, int columnIndex) {
                return (rowIndex < rows.size() && columnIndex < rows.get(rowIndex).size()) ?
                       rows.get(rowIndex).get(columnIndex) : "";
            }

            public void addRow(List<String> row) {
                this.rows.add(row);
            }

            public void removeRow(int rowIndex) {
                if (rowIndex >= 0 && rowIndex < rows.size()) {
                    this.rows.remove(rowIndex);
                }
            }

            public void addColumn(int columnIndex, List<String> columnValues) {
                for (int i = 0; i < rows.size(); i++) {
                    List<String> row = this.rows.get(i);
                    if (row.size() > columnIndex) {
                        row.set(columnIndex, columnValues.get(i));
                    } else {
                        for (int j = row.size(); j < columnIndex; j++) {
                            row.add("");
                        }
                        row.add(columnValues.get(i));
                    }
                }
            }

            public void removeColumn(int columnIndex) {
                for (int i = 0; i < rows.size(); i++) {
                    List<String> row = this.rows.get(i);
                    if (row.size() > columnIndex) {
                        row.remove(columnIndex);
                    }
                }
            }

            public void setCell(int rowIndex, int columnIndex, String value) {
                List<String> row = this.rows.get(rowIndex);
                while (row.size() <= columnIndex) {
                    row.add("");
                }
                row.set(columnIndex, value);
            }

            public String toString() {
                return "Sheet{" +
                        "rows=" + rows +
                        '}';
            }
        }

        static class PipelineResult {
            private final int filteredCount;
            private final double aggregateSum;
            private final String csvSnapshot;

            public PipelineResult(int filteredCount, double aggregateSum, String csvSnapshot) {
                this.filteredCount = filteredCount;
                this.aggregateSum = aggregateSum;
                this.csvSnapshot = csvSnapshot;
            }

            public int getFilteredCount() {
                return filteredCount;
            }

            public double getAggregateSum() {
                return aggregateSum;
            }

            public String getExportCSV() {
                return csvSnapshot;
            }

            public String toString() {
                return "PipelineResult{" +
                        "filteredCount=" + filteredCount +
                        ", aggregateSum=" + aggregateSum +
                        ", csvSnapshot='" + csvSnapshot + '\'' +
                        '}';
            }
        }
    }

}