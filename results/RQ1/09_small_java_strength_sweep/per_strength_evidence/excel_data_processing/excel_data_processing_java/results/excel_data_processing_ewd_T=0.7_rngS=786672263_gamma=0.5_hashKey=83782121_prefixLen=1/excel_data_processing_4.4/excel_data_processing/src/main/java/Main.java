import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Demo CSV Fixture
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

  public static class Sheet {
    private final List<List<String>> rows;

    Sheet(List<List<String>> rows) {
      this.rows = rows;
    }

    Sheet selectColumns(int... indices) {
      List<List<String>> selectedRows = rows.stream()
                                           .map(row -> Arrays.stream(indices)
                                                            .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                                            .collect(Collectors.toList()))
                                           .collect(Collectors.toList());
      return new Sheet(selectedRows);
    }

    Sheet filterEquals(int columnIndex, String value) {
      List<List<String>> filteredRows = rows.stream()
                                            .filter(row -> value.equals(row.get(columnIndex)))
                                            .collect(Collectors.toList());
      return new Sheet(filteredRows);
    }

    Sheet filterNonEmpty(int columnIndex) {
      List<List<String>> filteredRows = rows.stream()
                                            .filter(row -> !".".equals(row.get(columnIndex)))
                                            .collect(Collectors.toList());
      return new Sheet(filteredRows);
    }

    Sheet sortBy(int columnIndex) {
      List<List<String>> sortedRows = rows.stream()
                                         .sorted(Comparator.comparing(row -> row.get(columnIndex)))
                                         .collect(Collectors.toList());
      return new Sheet(sortedRows);
    }

    double sumColumn(int columnIndex) {
      return rows.stream()
                .mapToDouble(row -> {
                  try {
                    String cellValue = row.get(columnIndex).replace(",", "");
                    return Double.parseDouble(cellValue);
                  } catch (NumberFormatException e) {
                    return 0.0;
                  }
                })
                .sum();
    }

    String exportCSV() {
      return rows.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
    }
  }

  public static class Pipeline {
    private final String csvText;
    private List<List<String>> parsedRows;
    private boolean aggregateConfigured = false;
    private int aggregateColumn = -1;

    Pipeline(String csvText) {
      this.csvText = csvText;
    }

    Pipeline selectColumns(int... indices) {
      this.parsedRows = parseCSV(this.csvText);
      this.parsedRows = selectParsedColumns(parsedRows, indices);
      return this;
    }

    Pipeline filterEquals(int columnIndex, String value) {
      this.parsedRows = filterParsedRowsEquals(parsedRows, columnIndex, value);
      return this;
    }

    Pipeline filterNonEmpty(int columnIndex) {
      this.parsedRows = filterParsedRowsNonEmpty(parsedRows, columnIndex);
      return this;
    }

    Pipeline sortBy(int columnIndex) {
      this.parsedRows.sort(Comparator.comparing(row -> row.get(columnIndex)));
      return this;
    }

    Pipeline aggregateSum(int columnIndex) {
      this.aggregateColumn = columnIndex;
      this.aggregateConfigured = true;
      return this;
    }

    PipelineResult run() {
      Sheet sheet = new Sheet(parsedRows);
      double sumValue = aggregateConfigured ? sheet.sumColumn(aggregateColumn) : 0.0;
      String exportCSV = sheet.exportCSV();
      return new PipelineResult(exportCSV, exportCSV.lines().count(), sumValue);
    }

    private List<List<String>> parseCSV(String text) {
      return Arrays.stream(text.split("\\n+", 0))
                   .skip(1)
                   .map(row -> Arrays.asList(row.split("\\,", 0)))
                   .collect(Collectors.toList());
    }

    private List<List<String>> filterParsedRowsEquals(List<List<String>> parsedRows, int columnIndex, String value) {
      return parsedRows.stream()
                         .filter(row -> value.equals(row.get(columnIndex)))
                         .collect(Collectors.toList());
    }

    private List<List<String>> filterParsedRowsNonEmpty(List<List<String>> parsedRows, int columnIndex) {
      return parsedRows.stream()
                         .filter(row -> !".".equals(row.get(columnIndex)))
                         .collect(Collectors.toList());
    }

    private List<List<String>> selectParsedColumns(List<List<String>> parsedRows, int... indices) {
      return parsedRows.stream()
                         .map(row -> Arrays.stream(indices)
                                          .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                          .collect(Collectors.toList()))
                         .collect(Collectors.toList());
    }
  }

  public static class PipelineResult {
    private final String exportCSV;
    private final long filteredCount;
    private final double sumValue;

    PipelineResult(String exportCSV, long filteredCount, double sumValue) {
      this.exportCSV = exportCSV;
      this.filteredCount = (int) filteredCount;
      this.sumValue = sumValue;
    }

    public int getFilteredCount() {
      return (int) filteredCount;
    }

    public double getAggregateSum() {
      return sumValue;
    }

    public String getExportCSV() {
      return exportCSV;
    }
  }
}