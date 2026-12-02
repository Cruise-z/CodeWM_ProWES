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

    // Private helpers for pipeline operations
    private List<List<String>> parseCSV(String csvText) {
      String[] lines = csvText.trim().split("\r?\n");
      List<List<String>> parsedSheet = new ArrayList<>();
      for (String line : lines) {
        String[] cells = line.split(",");
        parsedSheet.add(Arrays.asList(cells));
      }
      if (!parsedSheet.isEmpty() && parsedSheet.get(parsedSheet.size() - 1).isEmpty()) {
        parsedSheet.remove(parsedSheet.size() - 1);
      }
      return parsedSheet;
    }

    private String exportCSV(List<List<String>> sheet) {
      return sheet.stream()
          .map(row -> String.join(",", row))
          .collect(Collectors.joining("\n"));
    }

    private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
      List<List<String>> result = new ArrayList<>();
      for (List<String> row : sheet) {
        List<String> newRow = new ArrayList<>();
        for (int index : indices) {
          if (index >= 0 && index < row.size()) {
            newRow.add(row.get(index));
          }
        }
        result.add(newRow);
      }
      return result;
    }

    private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
      return sheet.stream()
          .filter(row -> value.equals(row.getOrDefault(columnIndex, "")))
          .collect(Collectors.toList());
    }

    private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
          .filter(row -> !"".equals(row.getOrDefault(columnIndex, "")))
          .collect(Collectors.toList());
    }

    private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
      Comparator<List<String>> comparator = Comparator.comparing(row -> row.getOrDefault(columnIndex, ""));
      sheet.sort(comparator);
      return sheet;
    }

    private double sumColumn(List<List<String>> sheet, int columnIndex) {
      double sum = 0.0;
      for (List<String> row : sheet) {
        try {
          double value = Double.parseDouble(row.get(columnIndex));
          sum += value;
        } catch (NumberFormatException e) {
          // Ignore non-parseable values
        }
      }
      return sum;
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