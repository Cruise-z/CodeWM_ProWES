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


  // Nested Pipeline Class
  public static class Pipeline {
    private List<List<String>> sheet;
    private boolean hasHeader = true;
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
      if (sheet.isEmpty()) {
        return new PipelineResult(new ArrayList<>(), 0.0);
      }
      if (hasHeader) {
        List<String> header = sheet.remove(0);
      }
      sheet = applySelectionFilters();
      double sum = aggregateSumEnabled ? sumColumn(sheet, aggregateSumIndex) : 0.0;
      String exportCSV = exportCSV(sheet);
      return new PipelineResult(sheet, sum);
    }


    // Private Helper Methods
    private List<List<String>> parseCSV(String csv) {
      String[] lines = csv.split("\\r?\\n");
      List<List<String>> parsed = new ArrayList<>();
      for (String line : lines) {
        if (!line.trim().isEmpty()) {
          List<String> row = Arrays.asList(line.split(","));
          parsed.add(row);
        }
      }
      return parsed;
    }

    private List<List<String>> selectColumns(List<List<String>> sheet, int... indices) {
      List<List<String>> result = new ArrayList<>();
      for (List<String> row : sheet) {
        result.add(Arrays.stream(indices)
                         .mapToObj(i -> i < row.size() ? row.get(i) : "")
                         .collect(Collectors.toList()));
      }
      return result;
    }

    private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && value.equals(row.get(columnIndex)))
                  .collect(Collectors.toList());
    }

    private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                  .collect(Collectors.toList());
    }

    private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
      sheet.sort(Comparator.comparing(row -> columnIndex < row.size() ? row.get(columnIndex) : ""));
      return sheet;
    }

    private List<List<String>> applySelectionFilters() {
      return sheet;
    }

    private String exportCSV(List<List<String>> sheet) {
      return sheet.stream()
                  .map(row -> String.join(",", row))
                  .collect(Collectors.joining("\n"));
    }

    private double sumColumn(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .mapToDouble(row -> {
                    String cell = row.get(columnIndex);
                    try {
                      return Double.parseDouble(cell);
                    } catch (NumberFormatException e) {
                      return 0.0;
                    }
                  })
                  .sum();
    }
  }


  // Nested PipelineResult Class
  public static class PipelineResult {
    private final List<List<String>> filteredRows;
    private final double aggregateSum;

    public PipelineResult(List<List<String>> filteredRows, double aggregateSum) {
      this.filteredRows = filteredRows;
      this.aggregateSum = aggregateSum;
    }

    public int getFilteredCount() {
      return filteredRows.size();
    }

    public double getAggregateSum() {
      return aggregateSum;
    }

    public String getExportCSV() {
      return Main.Pipeline.exportCSV(filteredRows);
    }
  }
}