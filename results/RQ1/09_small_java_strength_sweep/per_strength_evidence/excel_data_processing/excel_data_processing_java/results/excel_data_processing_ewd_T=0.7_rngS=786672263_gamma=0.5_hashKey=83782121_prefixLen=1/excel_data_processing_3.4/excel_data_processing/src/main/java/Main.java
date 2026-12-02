import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Public static methods from the design
  public static void main(String[] args) {
    demoPipeline();
  }

  public static PipelineResult demoPipeline() {
    String demoCsvFixture = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
    Pipeline pipeline = new Pipeline(demoCsvFixture)
        .selectColumns(0, 1, 2)
        .filterEquals(0, "US")
        .filterEquals(1, "Widget")
        .filterNonEmpty(2)
        .sortBy(2)
        .aggregateSum(2);
    return pipeline.run();
  }

  // Nested Pipeline class as per design
  public static class Pipeline {

    private List<List<String>> sheet;
    private boolean aggregateSumEnabled = false;
    private int aggregateSumIndex = -1;

    public Pipeline(String csvText) {
      sheet = parseCSV(csvText);
    }

    public Pipeline selectColumns(int... indices) {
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
      this.aggregateSumEnabled = true;
      this.aggregateSumIndex = columnIndex;
      return this;
    }

    public PipelineResult run() {
      int filteredCount = sheet.size();
      double aggregateSum = aggregateSumEnabled ? sumColumn(sheet, aggregateSumIndex) : 0.0;
      String exportCSV = exportCSV(sheet);
      return new PipelineResult(filteredCount, aggregateSum, exportCSV);
    }

    // Private helper method for CSV parsing
    private List<List<String>> parseCSV(String csvText) {
      return Arrays.stream(csvText.split("\n"))
                   .skip(csvText.endsWith("\n") && !csvText.endsWith("\r\n") ? 1 : 0)
                   .map(row -> Arrays.asList(row.split(",", -1))) // -1 to keep empty cells between commas
                   .collect(Collectors.toList());
    }

    // Private helper method for exporting CSV
    private String exportCSV(List<List<String>> sheet) {
      return sheet.stream()
                  .map(row -> String.join(",", row))
                  .collect(Collectors.joining("\n"));
    }

    // Private helper method for selecting columns
    private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
      return sheet.stream()
                  .map(row -> Arrays.stream(indices)
                                      .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                      .collect(Collectors.toList()))
                  .collect(Collectors.toList());
    }

    // Private helper method for filter rows equal to given value
    private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)))
                  .collect(Collectors.toList());
    }

    // Private helper method for filter rows non-empty
    private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && !".".equals(row.get(columnIndex)))
                  .collect(Collectors.toList());
    }

    // Private helper method for sorting
    private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .sorted(Comparator.comparing(row -> columnIndex < row.size() ? row.get(columnIndex) : ""))
                  .collect(Collectors.toList());
    }

    // Private helper method for summing column
    private double sumColumn(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .mapToDouble(row -> columnIndex < row.size()
                                      ? parseDoubleOrZero(row.get(columnIndex))
                                      : 0.0)
                  .sum();
    }

    // Private helper method for parsing double
    private double parseDoubleOrZero(String value) {
      try {
        return Double.parseDouble(value);
      } catch (NumberFormatException e) {
        return 0.0;
      }
    }
  }

  // Nested PipelineResult class as per design
  public static class PipelineResult {
    private final int filteredCount;
    private final double aggregateSum;
    private final String exportCSV;

    PipelineResult(int filteredCount, double aggregateSum, String exportCSV) {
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