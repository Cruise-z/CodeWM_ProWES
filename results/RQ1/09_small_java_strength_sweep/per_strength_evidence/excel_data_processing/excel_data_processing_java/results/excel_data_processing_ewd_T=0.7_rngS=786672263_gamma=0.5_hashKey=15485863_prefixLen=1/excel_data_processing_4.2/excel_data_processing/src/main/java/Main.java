import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsv = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
        Pipeline pipeline = new Pipeline(demoCsv)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);
        return pipeline.run();
    }

    public static class Pipeline {
        private List<List<String>> sheet;
        private boolean sumConfigured = false;
        private int sumColumnIndex;
        private double aggregateSum = 0.0;

        public Pipeline(String csvText) {
            sheet = parseCSV(csvText);
        }

        private List<List<String>> parseCSV(String csvText) {
            List<List<String>> result = new ArrayList<>();
            for (String line : csvText.split("\r?\n")) {
                if (!line.isEmpty()) {
                    result.add(Arrays.asList(line.split(",")));
                }
            }
            return result;
        }

        private String exportCSV(List<List<String>> sheet) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sheet.size(); i++) {
                List<String> row = sheet.get(i);
                for (int j = 0; j < row.size(); j++) {
                    if (j != 0) {
                        sb.append(",");
                    }
                    sb.append(row.get(j));
                }
                if (i < sheet.size() - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }

        private Sheet selectColumns(List<List<String>> sheet, int[] indices) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                List<String> newRow = new ArrayList<>();
                for (int index : indices) {
                    if (index < row.size()) {
                        newRow.add(row.get(index));
                    } else {
                        newRow.add("");
                    }
                }
                newSheet.add(newRow);
            }
            return newSheet;
        }

        private Sheet filterEquals(List<List<String>> sheet, int col, String value) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (row.get(col).equals(value)) {
                    newSheet.add(row);
                }
            }
            return newSheet;
        }

        private Sheet filterNonEmpty(List<List<String>> sheet, int col) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                if (!row.get(col).isEmpty()) {
                    newSheet.add(row);
                }
            }
            return newSheet;
        }

        private Sheet sortBy(List<List<String>> sheet, int col) {
            List<List<String>> newSheet = new ArrayList<>(sheet);
            Collections.sort(newSheet, new Comparator<List<String>>() {
                @Override
                public int compare(List<String> o1, List<String> o2) {
                    return o1.get(col).compareTo(o2.get(col));
                }
            });
            return newSheet;
        }

        private double sumColumn(List<List<String>> sheet, int col) {
            double sum = 0.0;
            for (List<String> row : sheet) {
                try {
                    sum += Double.parseDouble(row.get(col));
                } catch (NumberFormatException e) {
                    // Ignore non-numeric values
                }
            }
            return sum;
        }

        private Sheet cloneSheet(List<List<String>> sheet) {
            List<List<String>> newSheet = new ArrayList<>();
            for (List<String> row : sheet) {
                newSheet.add(new ArrayList<>(row));
            }
            return newSheet;
        }

        private interface Sheet {
            int size();

            List<String> get(int i);

            void clear();
        }

        @SafeVarargs
        public final Pipeline selectColumns(int... indices) {
            sheet = selectColumns(sheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            sheet = filterEquals(sheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            sheet = filterNonEmpty(sheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            sheet = sortBy(sheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            sumConfigured = true;
            sumColumnIndex = columnIndex;
            return this;
        }

        public PipelineResult run() {
            List<List<String>> snapshot = cloneSheet(sheet);
            int filteredCount = sheet.size();
            double calculatedSum = sumConfigured ? sumColumn(sheet, sumColumnIndex) : 0.0;
            String csvExport = exportCSV(sheet);
            sheet.clear();
            sumConfigured = false;
            sumColumnIndex = -1;
            aggregateSum = calculatedSum;
            return new PipelineResult(snapshot, filteredCount, calculatedSum, csvExport);
        }
    }

    public static class PipelineResult implements Pipeline.Sheet {
        private final List<List<String>> rows;
        private final int filteredCount;
        private final double aggregateSum;
        private final String exportCsv;

        private PipelineResult(List<List<String>> rows, int filteredCount, double aggregateSum, String exportCsv) {
            this.rows = rows;
            this.filteredCount = filteredCount;
            this.aggregateSum = aggregateSum;
            this.exportCsv = exportCsv;
        }

        @Override
        public int size() {
            return rows.size();
        }

        @Override
        public List<String> get(int i) {
            return rows.get(i);
        }

        @Override
        public void clear() {
            rows.clear();
        }

        public int getFilteredCount() {
            return filteredCount;
        }

        public double getAggregateSum() {
            return aggregateSum;
        }

        public String getExportCSV() {
            return exportCsv;
        }
    }
}