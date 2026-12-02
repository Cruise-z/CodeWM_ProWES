import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Public static methods
  public static void main(String[] args) {
    demoPipeline();
  }

  public static PipelineResult demoPipeline() {
    String demoCsv = "region,product,qty,price\nUS,Widget,3,9.99\nEU,Widget,2,8.50\nUS,Gadget,,12.00\nUS,Widget,foo,7.25\nAPAC,Widget,5,8.00\nUS,Widget,1,";
    Pipeline pipeline = new Pipeline(demoCsv);
    pipeline.selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
    return pipeline.run();
  }


  // Nested Pipeline class
  public static class Pipeline {
    private List<List<String>> sheet;
    private boolean hasHeader = true;
    private boolean aggregateConfigured = false;
    private int aggregateColumnIndex = -1;
    private List<List<String>> filteredSheet;

    public Pipeline(String csvText) {
      this.sheet = parseCSV(csvText);
      this.filteredSheet = new ArrayList<>(this.sheet);
    }

    public Pipeline selectColumns(int... indices) {
      filteredSheet = filteredSheet.stream()
              .map(row -> Arrays.stream(indices)
                      .mapToObj(i -> i < row.size() ? row.get(i) : "")
                      .collect(Collectors.toList()))
              .collect(Collectors.toList());
      hasHeader = true; // Reset header status after selection
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      filteredSheet = filteredSheet.stream()
              .skip(hasHeader ? 1 : 0) // Skip header if present
              .filter(row -> value.equals(row.getOrDefault(columnIndex, "")))
              .collect(Collectors.toList());
      hasHeader = false; // Header is lost after filtering
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      filteredSheet = filteredSheet.stream()
              .skip(hasHeader ? 1 : 0) // Skip header if present
              .filter(row -> !"".equals(row.getOrDefault(columnIndex, "")))
              .collect(Collectors.toList());
      hasHeader = false; // Header is lost after filtering
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      Comparator<List<String>> comparator = Comparator.comparing(row -> row.getOrDefault(columnIndex, ""));
      filteredSheet = filteredSheet.stream()
              .sorted(comparator)
              .collect(Collectors.toList());
      hasHeader = false; // Header is lost after sorting
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.aggregateColumnIndex = columnIndex;
      this.aggregateConfigured = true;
      hasHeader = false; // Header is lost after aggregation configuration
      return this;
    }

    public PipelineResult run() {
      int filteredCount = filteredSheet.size();
      double aggregateSum = 0.0;
      if (aggregateConfigured) {
        aggregateSum = sumColumn(filteredSheet, aggregateColumnIndex);
      }
      String exportCSV = exportCSV(filteredSheet);
      return new PipelineResult(filteredCount, aggregateSum, exportCSV);
    }
  }


  // Nested PipelineResult class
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


  // Private helper methods
  private static List<List<String>> parseCSV(String csv) {
    String[] lines = csv.split("\r?\n");
    return Arrays.stream(lines)
            .skip(lines[lines.length - 1].isBlank() ? 1 : 0) // Drop only trailing empty line(s)
            .map(line -> Arrays.asList(line.split(",", -1))) // Preserve empty cells between commas
            .collect(Collectors.toList());
  }

  private static String exportCSV(List<List<String>> sheet) {
    StringBuilder csvBuilder = new StringBuilder();
    for (int i = 0; i < sheet.size(); i++) {
      List<String> row = sheet.get(i);
      for (int j = 0; j < row.size(); j++) {
        csvBuilder.append(row.get(j));
        if (j < row.size() - 1) {
          csvBuilder.append(",");
        }
      }
      if (i < sheet.size() - 1) {
        csvBuilder.append("\n");
      }
    }
    return csvBuilder.toString();
  }

  private static double sumColumn(List<List<String>> sheet, int columnIndex) {
    double sum = 0.0;
    for (List<String> row : sheet) {
      try {
        String cellValue = row.get(columnIndex);
        if (!cellValue.isEmpty()) {
          sum += Double.parseDouble(cellValue);
        }
      } catch (NumberFormatException e) {
        // Ignore non-parseable values
      }
    }
    return sum;
  }
}