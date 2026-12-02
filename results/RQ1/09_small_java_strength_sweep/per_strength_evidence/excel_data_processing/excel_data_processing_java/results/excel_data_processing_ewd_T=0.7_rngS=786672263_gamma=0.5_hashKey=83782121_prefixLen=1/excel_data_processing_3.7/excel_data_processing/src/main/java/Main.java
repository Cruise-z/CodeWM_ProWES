import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Public static methods from API contract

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
      this.sheet = parseCSV(csvText);
    }

    public Pipeline selectColumns(int... indices) {
      this.sheet = selectColumns(sheet, indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      this.sheet = filterEquals(sheet, columnIndex, value);
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      this.sheet = filterNonEmpty(sheet, columnIndex);
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.sheet = sortBy(sheet, columnIndex);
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
      String exportCSV = exportCSV(this.sheet);
      return new PipelineResult(filteredCount, aggregateSum, exportCSV);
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
      return this.filteredCount;
    }

    public double getAggregateSum() {
      return this.aggregateSum;
    }

    public String getExportCSV() {
      return this.exportCSV;
    }
  }

  // Private static methods to support the pipeline operations

  private static List<List<String>> parseCSV(String csv) {
    if (csv == null || csv.trim().isEmpty()) {
      return Collections.emptyList();
    }
    return Arrays.stream(csv.split("\r?\n"))
        .map(row -> Arrays.asList(row.split(",", -1))) // preserve empty cells between commas
        .collect(Collectors.toList());
  }

  private static String exportCSV(List<List<String>> sheet) {
    if (sheet.isEmpty()) {
      return "";
    }
    StringBuilder csvBuilder = new StringBuilder();
    for (int i = 0; i < sheet.size(); ++i) {
      for (int j = 0; j < sheet.get(i).size(); ++j) {
        if (j > 0 && sheet.get(i).get(j - 1).isEmpty()) {
          csvBuilder.append(",");
        }
        if (j > 0 && sheet.get(i).get(j) == null) {
          csvBuilder.append(",");
        }
        if (j > 0 && sheet.get(i).get(j) != null && sheet.get(i).get(j - 1).isEmpty()) {
          csvBuilder.append(",");
        }
        if (sheet.get(i).get(j) == null) {
          csvBuilder.append("");
        }
        if (sheet.get(i).get(j) != null) {
          csvBuilder.append(sheet.get(i).get(j));
        }
      }
      if (i != sheet.size() - 1) {
        csvBuilder.append("\n");
      }
    }
    return csvBuilder.toString();
  }

  private static List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
    if (indices.length == 0 || sheet.isEmpty()) {
      return sheet;
    }
    int maxCol = indices[indices.length - 1];
    for (List<String> row : sheet) {
      for (int i = row.size(); i < maxCol; ++i) {
        row.add("");
      }
    }
    return sheet.stream()
        .map(row -> Arrays.stream(indices).mapToObj(i -> safeGet(row, i)).collect(Collectors.toList()))
        .collect(Collectors.toList());
  }

  private static String safeGet(List<String> row, int index) {
    if (index >= row.size()) {
      throw new IndexOutOfBoundsException();
    }
    return row.get(index);
  }

  private static List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
    if (sheet.isEmpty()) {
      return sheet;
    }
    if (value == null) {
      throw new IllegalArgumentException("value cannot be null");
    }
    return sheet.stream()
        .filter(row -> Objects.equals(value, safeGet(row, columnIndex)))
        .collect(Collectors.toList());
  }

  private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
    if (sheet.isEmpty()) {
      return sheet;
    }
    return sheet.stream()
        .filter(row -> !safeGet(row, columnIndex).isEmpty())
        .collect(Collectors.toList());
  }

  private static List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
    if (sheet.isEmpty()) {
      return sheet;
    }
    Comparator<List<String>> comparator = Comparator.comparing(row -> safeGet(row, columnIndex));
    return sheet.stream()
        .sorted(comparator)
        .collect(Collectors.toList());
  }

  private static double sumColumn(List<List<String>> sheet, int columnIndex) {
    if (sheet.isEmpty()) {
      return 0;
    }
    double sum = 0;
    for (List<String> row : sheet) {
      String cell = safeGet(row, columnIndex);
      try {
        sum += Double.parseDouble(cell);
      } catch (NumberFormatException e) {
        // Ignore non-parseable values
      }
    }
    return sum;
  }
}