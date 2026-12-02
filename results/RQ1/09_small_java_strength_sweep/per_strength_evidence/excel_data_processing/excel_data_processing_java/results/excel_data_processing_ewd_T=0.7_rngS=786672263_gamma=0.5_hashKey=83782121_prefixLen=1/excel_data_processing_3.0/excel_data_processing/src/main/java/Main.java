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
    private List<Integer> selectedIndices = null;
    private List<Integer> filterEqColIndices = new ArrayList<>();
    private List<String> filterEqValues = new ArrayList<>();
    private List<Integer> filterNonEmptyColIndices = new ArrayList<>();
    private Integer sortByColIndex = null;
    private Integer aggregateSumColIndex = null;

    public Pipeline(String csvText) {
      sheet = parseCSV(csvText);
    }

    public Pipeline selectColumns(int... indices) {
      this.selectedIndices = Arrays.asList(indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      this.filterEqColIndices.add(columnIndex);
      this.filterEqValues.add(value);
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      this.filterNonEmptyColIndices.add(columnIndex);
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.sortByColIndex = columnIndex;
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.aggregateSumColIndex = columnIndex;
      return this;
    }

    public PipelineResult run() {
      List<List<String>> filteredSheet = sheet.stream()
              .skip(1) // Skip header
              .filter(this::applyFilterEquals)
              .filter(this::applyFilterNonEmpty)
              .collect(Collectors.toList());

      if (selectedIndices != null) {
        filteredSheet = selectColumns(filteredSheet, selectedIndices.stream().mapToInt(i -> i).toArray());
      }

      if (sortByColIndex != null) {
        filteredSheet = sortBy(filteredSheet, sortByColIndex);
      }

      double sum = (aggregateSumColIndex != null) ? sumColumn(filteredSheet, aggregateSumColIndex) : 0.0;

      PipelineResult result = new PipelineResult();
      result.setFilteredCount(filteredSheet.size());
      result.setAggregateSum(sum);
      result.setRowsSnapshot(filteredSheet);

      return result;
    }

    private boolean applyFilterEquals(List<String> row) {
      for (int i = 0; i < filterEqColIndices.size(); ++i) {
        if (!row.get(filterEqColIndices.get(i)).equals(filterEqValues.get(i))) {
          return false;
        }
      }
      return true;
    }

    private boolean applyFilterNonEmpty(List<String> row) {
      for (Integer index : filterNonEmptyColIndices) {
        if (row.get(index).isEmpty()) {
          return false;
        }
      }
      return true;
    }
  }


  // Nested PipelineResult Class
  public static class PipelineResult {
    private int filteredCount;
    private double aggregateSum;
    private List<List<String>> rowsSnapshot;

    public int getFilteredCount() {
      return filteredCount;
    }

    public double getAggregateSum() {
      return aggregateSum;
    }

    public String getExportCSV() {
      StringBuilder csvBuilder = new StringBuilder();
      for (List<String> row : rowsSnapshot) {
        String rowString = String.join(",", row);
        if (csvBuilder.length() > 0) {
          csvBuilder.append("\n");
        }
        csvBuilder.append(rowString);
      }
      return csvBuilder.toString();
    }

    public void setFilteredCount(int count) {
      this.filteredCount = count;
    }

    public void setAggregateSum(double sum) {
      this.aggregateSum = sum;
    }

    public void setRowsSnapshot(List<List<String>> snapshot) {
      this.rowsSnapshot = snapshot;
    }
  }


  // Private Helper Methods
  private static List<List<String>> parseCSV(String csv) {
    List<List<String>> result = new LinkedList<>();
    for (String line : csv.split("\\n")) {
      result.add(Arrays.asList(line.split(",", -1)));
    }
    if (!result.isEmpty() && result.get(result.size() - 1).isEmpty()) {
      result.remove(result.size() - 1);
    }
    return result;
  }

  private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
    if (indices == null) {
      throw new IllegalArgumentException("indices array is null");
    }
    for (int index : indices) {
      if (index >= sheet.get(0).size() || index < 0) {
        throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
      }
    }
    return sheet.stream()
            .map(row -> Arrays.stream(indices).mapToObj(i -> row.get(i)).collect(Collectors.toList()))
            .collect(Collectors.toList());
  }

  private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
    if (sheet.isEmpty() || sheet.get(0).size() <= col) {
      throw new IllegalArgumentException("Invalid column index " + col);
    }
    return sheet.stream()
            .filter(row -> value.equals(row.get(col)))
            .collect(Collectors.toList());
  }

  private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
    if (sheet.isEmpty() || sheet.get(0).size() <= col) {
      throw new IllegalArgumentException("Invalid column index " + col);
    }
    return sheet.stream()
            .filter(row -> !row.get(col).isEmpty())
            .collect(Collectors.toList());
  }

  private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
    if (sheet.isEmpty() || sheet.get(0).size() <= col) {
      throw new IllegalArgumentException("Invalid column index " + col);
    }
    return sheet.stream()
            .sorted(Comparator.comparing(row -> row.get(col), Comparator.naturalOrder()))
            .collect(Collectors.toList());
  }

  private static double sumColumn(List<List<String>> sheet, int col) {
    if (sheet.isEmpty() || sheet.get(0).size() <= col) {
      throw new IllegalArgumentException("Invalid column index " + col);
    }
    double sum = 0;
    for (List<String> row : sheet) {
      try {
        sum += Double.parseDouble(row.get(col));
      } catch (NumberFormatException e) {
        // Ignore non-parseable values
      }
    }
    return sum;
  }
}