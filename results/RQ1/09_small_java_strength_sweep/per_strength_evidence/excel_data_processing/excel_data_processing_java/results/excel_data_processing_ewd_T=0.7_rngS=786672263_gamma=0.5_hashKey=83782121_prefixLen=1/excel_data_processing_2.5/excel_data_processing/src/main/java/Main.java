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
    private List<Integer> selectedIndices = null;
    private List<Integer> filterIndices = new ArrayList<>();
    private List<String> filterValues = new ArrayList<>();
    private List<Integer> nonEmptyFilterIndices = new ArrayList<>();
    private Integer sortByIndex = null;
    private Integer sumIndex = null;

    public Pipeline(String csvText) {
      this.sheet = parseCSV(csvText);
    }

    public Pipeline selectColumns(int... indices) {
      this.selectedIndices = Arrays.asList(indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      this.filterIndices.add(columnIndex);
      this.filterValues.add(value);
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      this.nonEmptyFilterIndices.add(columnIndex);
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.sortByIndex = columnIndex;
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.sumIndex = columnIndex;
      return this;
    }

    public PipelineResult run() {
      List<List<String>> resultSheet = new ArrayList<>(sheet);

      // Apply selected columns
      if (selectedIndices != null) {
        resultSheet = selectColumns(resultSheet, selectedIndices.stream().mapToInt(i -> i).toArray());
      }

      // Apply filters
      for (int i = 0; i < filterIndices.size(); i++) {
        resultSheet = filterEquals(resultSheet, filterIndices.get(i), filterValues.get(i));
      }
      for (int index : nonEmptyFilterIndices) {
        resultSheet = filterNonEmpty(resultSheet, index);
      }

      // Apply sort
      if (sortByIndex != null) {
        resultSheet = sortBy(resultSheet, sortByIndex);
      }

      // Calculate sum and create result
      double sum = (sumIndex != null) ? sumColumn(resultSheet, sumIndex) : 0.0;
      PipelineResult pipelineResult = new PipelineResult(resultSheet);
      pipelineResult.setFilteredCount(resultSheet.size());
      pipelineResult.setAggregateSum(sum);
      pipelineResult.setExportCSV(exportCSV(resultSheet));

      return pipelineResult;
    }

    private List<List<String>> parseCSV(String csv) {
      List<List<String>> result = new LinkedList<>();
      for (String line : csv.split("\n")) {
        result.add(Arrays.asList(line.split(",", -1)));
      }
      // Remove trailing empty line if present
      if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
        result.remove(result.size() - 1);
      }
      return result;
    }

    private String exportCSV(List<List<String>> sheet) {
      return sheet.stream()
                  .map(row -> String.join(",", row))
                  .collect(Collectors.joining("\n"));
    }

    private List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
      List<List<String>> result = new LinkedList<>();
      for (List<String> row : sheet) {
        result.add(Arrays.stream(indices)
                         .mapToObj(index -> index < row.size() ? row.get(index) : "")
                         .collect(Collectors.toList()));
      }
      return result;
    }

    private List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && Objects.equals(row.get(columnIndex), value))
                  .collect(Collectors.toList());
    }

    private List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
      return sheet.stream()
                  .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                  .collect(Collectors.toList());
    }

    private List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
      Comparator<List<String>> comparator = Comparator.comparing(row -> 
          columnIndex < row.size() ? row.get(columnIndex) : "");
      sheet.sort(comparator);
      return sheet;
    }

    private double sumColumn(List<List<String>> sheet, int columnIndex) {
      double sum = 0.0;
      for (List<String> row : sheet) {
        try {
          if (columnIndex < row.size()) {
            sum += Double.parseDouble(row.get(columnIndex));
          }
        } catch (NumberFormatException e) {
          // Ignore non-parseable values
        }
      }
      return sum;
    }
  }

  // Nested PipelineResult class
  public static class PipelineResult {
    private List<List<String>> rows;
    private int filteredCount;
    private double aggregateSum;

    PipelineResult(List<List<String>> rows) {
      this.rows = rows;
    }

    public int getFilteredCount() {
      return filteredCount;
    }

    public double getAggregateSum() {
      return aggregateSum;
    }

    public String getExportCSV() {
      return String.join("\n", rows.stream()
                                  .map(row -> String.join(",", row))
                                  .collect(Collectors.toList()));
    }

    void setFilteredCount(int count) {
      this.filteredCount = count;
    }

    void setAggregateSum(double sum) {
      this.aggregateSum = sum;
    }

    void setExportCSV(String csv) {
      // No-op as rows are sufficient to regenerate CSV
    }
  }
}