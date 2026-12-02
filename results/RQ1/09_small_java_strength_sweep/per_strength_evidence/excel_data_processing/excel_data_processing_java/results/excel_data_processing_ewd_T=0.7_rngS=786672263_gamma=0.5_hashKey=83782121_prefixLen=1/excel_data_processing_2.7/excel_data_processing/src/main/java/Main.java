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
      this.filteredSheet = selectColumnsHelper(this.filteredSheet, indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      this.filteredSheet = filterEqualsHelper(this.filteredSheet, columnIndex, value);
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      this.filteredSheet = filterNonEmptyHelper(this.filteredSheet, columnIndex);
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.filteredSheet = sortByHelper(this.filteredSheet, columnIndex);
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.aggregateColumnIndex = columnIndex;
      this.aggregateConfigured = true;
      return this;
    }

    public PipelineResult run() {
      int filteredCount = this.filteredSheet.size();
      double aggregateSum = 0.0;
      if (this.aggregateConfigured) {
        aggregateSum = sumColumnHelper(this.filteredSheet, this.aggregateColumnIndex);
      }
      String exportCSV = exportCSVHelper(this.filteredSheet);
      return new PipelineResult(filteredCount, aggregateSum, exportCSV);
    }


    // Private Helper Methods

    private List<List<String>> parseCSV(String csvText) {
      List<List<String>> result = new ArrayList<>();
      String[] lines = csvText.trim().split("\n");
      for (String line : lines) {
        String[] parts = line.split(",");
        result.add(Arrays.asList(parts));
      }
      return result;
    }

    private String exportCSVHelper(List<List<String>> sheet) {
      StringBuilder csvBuilder = new StringBuilder();
      for (List<String> row : sheet) {
        csvBuilder.append(row.stream().collect(Collectors.joining(","))).append("\n");
      }
      if (!csvBuilder.isEmpty()) {
        csvBuilder.setLength(csvBuilder.length() - 1); // Remove trailing newline
      }
      return csvBuilder.toString();
    }

    private List<List<String>> selectColumnsHelper(List<List<String>> sheet, int... indices) {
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

    private List<List<String>> filterEqualsHelper(List<List<String>> sheet, int columnIndex, String value) {
      return sheet.stream()
              .filter(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)))
              .collect(Collectors.toList());
    }

    private List<List<String>> filterNonEmptyHelper(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
              .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
              .collect(Collectors.toList());
    }

    private List<List<String>> sortByHelper(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
              .sorted(Comparator.comparing(row -> columnIndex < row.size() ? row.get(columnIndex) : ""))
              .collect(Collectors.toList());
    }

    private double sumColumnHelper(List<List<String>> sheet, int columnIndex) {
      double sum = 0.0;
      for (List<String> row : sheet) {
        if (columnIndex < row.size()) {
          try {
            sum += Double.parseDouble(row.get(columnIndex));
          } catch (NumberFormatException e) {
            // Ignore non-parseable values
          }
        }
      }
      return sum;
    }
  }


  // Nested PipelineResult class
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
      return this.filteredCount;
    }

    public double getAggregateSum() {
      return this.aggregateSum;
    }

    public String getExportCSV() {
      return this.exportCSV;
    }
  }
}