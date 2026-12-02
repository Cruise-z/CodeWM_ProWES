import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    private final String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    public static void main(String[] args) {
        // Run a deterministic in-memory demo pipeline
        demoPipeline();
    }

    public static PipelineResult demoPipeline() {
        String demoCsv = new Main().demoCsvFixture;
        return new Pipeline(demoCsv)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    private Sheet parseCSV(String csv) {
        String[] lines = csv.split("\r?\n");
        List<List<String>> rows = Arrays.stream(lines)
                                        .map(line -> List.of(line.split(",", -1)))
                                        .collect(Collectors.toList());
        return new Sheet(rows.subList(1, rows.size()), rows.get(0));
    }

    private String exportCSV(Sheet sheet) {
        List<String> csvRows = new ArrayList<>();
        csvRows.add(String.join(",", sheet.header));
        csvRows.addAll(sheet.rows.stream()
                               .map(row -> String.join(",", row))
                               .collect(Collectors.toList()));
        return String.join("\n", csvRows);
    }

    private Sheet selectColumns(Sheet sheet, int... indices) {
        List<List<String>> filteredRows = sheet.rows.stream()
                                                  .map(row -> {
                                                      List<String> newRow = new ArrayList<>();
                                                      for (int index : indices) {
                                                          if (index < row.size()) {
                                                              newRow.add(row.get(index));
                                                          } else {
                                                              newRow.add("");
                                                          }
                                                      }
                                                      return newRow;
                                                  })
                                                  .collect(Collectors.toList());
        List<String> newHeader = Arrays.stream(indices)
                                        .mapToObj(idx -> idx < sheet.header.size() ? sheet.header.get(idx) : "")
                                        .collect(Collectors.toList());
        return new Sheet(filteredRows, newHeader);
    }

    private Sheet filterEquals(Sheet sheet, int col, String value) {
        List<List<String>> filteredRows = sheet.rows.stream()
                                                  .filter(row -> col < row.size() && value.equals(row.get(col)))
                                                  .collect(Collectors.toList());
        return new Sheet(filteredRows, sheet.header);
    }

    private Sheet filterNonEmpty(Sheet sheet, int col) {
        List<List<String>> filteredRows = sheet.rows.stream()
                                                  .filter(row -> col < row.size() && !"".equals(row.get(col)))
                                                  .collect(Collectors.toList());
        return new Sheet(filteredRows, sheet.header);
    }

    private Sheet sortBy(Sheet sheet, int col) {
        List<List<String>> sortedRows = new ArrayList<>(sheet.rows);
        Comparator<List<String>> comparator = Comparator.comparing((List<String> row) -> col < row.size() ? row.get(col) : "");
        sortedRows.sort(comparator);
        return new Sheet(sortedRows, sheet.header);
    }

    private double sumColumn(Sheet sheet, int col) {
        return sheet.rows.stream()
                        .mapToDouble(row -> {
                            try {
                                return col < row.size() && !"".equals(row.get(col)) ? Double.parseDouble(row.get(col)) : 0.0;
                            } catch (NumberFormatException e) {
                                return 0.0;
                            }
                        })
                        .sum();
    }

    public static class Pipeline {

        private final String initialCsvText;
        private List<Integer> selectedIndices;
        private List<Predicate<List<String>>> filters;
        private Integer sortColIdx;
        private Integer aggregateColIdx;
        private Sheet currentSheet;

        public Pipeline(String csvText) {
            this.initialCsvText = csvText;
            this.currentSheet = new Main().parseCSV(initialCsvText);
            this.filters = new ArrayList<>();
        }

        public Pipeline selectColumns(int... indices) {
            this.selectedIndices = Arrays.asList(indices);
            this.currentSheet = new Main().selectColumns(this.currentSheet, indices);
            return this;
        }

        public Pipeline filterEquals(int columnIndex, String value) {
            this.filters.add(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)));
            this.currentSheet = new Main().filterEquals(this.currentSheet, columnIndex, value);
            return this;
        }

        public Pipeline filterNonEmpty(int columnIndex) {
            this.filters.add(row -> columnIndex < row.size() && !"".equals(row.get(columnIndex)));
            this.currentSheet = new Main().filterNonEmpty(this.currentSheet, columnIndex);
            return this;
        }

        public Pipeline sortBy(int columnIndex) {
            this.sortColIdx = columnIndex;
            this.currentSheet = new Main().sortBy(this.currentSheet, columnIndex);
            return this;
        }

        public Pipeline aggregateSum(int columnIndex) {
            this.aggregateColIdx = columnIndex;
            return this;
        }

        public PipelineResult run() {
            // Reapply all transformations deterministically in correct order
            this.currentSheet = new Main().parseCSV(initialCsvText);

            if (this.selectedIndices != null) {
                this.currentSheet = new Main().selectColumns(this.currentSheet, this.selectedIndices.stream().mapToInt(i -> i).toArray());
            }

            for (Predicate<List<String>> filter : this.filters) {
                this.currentSheet = new Main().filterCustom(this.currentSheet, filter);
            }

            if (this.sortColIdx != null) {
                this.currentSheet = new Main().sortBy(this.currentSheet, this.sortColIdx);
            }

            double sum = 0.0;
            if (this.aggregateColIdx != null) {
                sum = new Main().sumColumn(this.currentSheet, this.aggregateColIdx);
            }

            String exportCsv = new Main().exportCSV(this.currentSheet);
            return new PipelineResult(currentSheet.rows.size(), sum, exportCsv);
        }

        private Sheet filterCustom(Sheet sheet, Predicate<List<String>> predicate) {
            List<List<String>> filteredRows = sheet.rows.stream()
                                                    .filter(predicate)
                                                    .collect(Collectors.toList());
            return new Sheet(filteredRows, sheet.header);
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

    private interface Sheet {
        List<List<String>> rows;
        List<String> header;
    }

    private record Sheet(List<List<String>> rows, List<String> header) implements Sheet {}

    private interface Predicate<T> {
        boolean test(T t);
    }
}