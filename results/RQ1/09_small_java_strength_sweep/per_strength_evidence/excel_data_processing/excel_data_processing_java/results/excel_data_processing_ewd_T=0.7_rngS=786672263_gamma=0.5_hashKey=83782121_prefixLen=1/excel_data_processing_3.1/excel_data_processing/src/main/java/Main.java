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
      return this.filteredCount;
    }

    public double getAggregateSum() {
      return this.aggregateSum;
    }

    public String getExportCSV() {
      StringBuilder csvBuilder = new StringBuilder();
      for (List<String> row : rowsSnapshot) {
        if (csvBuilder.length() > 0) {
          csvBuilder.append("\n");
        }
        csvBuilder.append(String.join(",", row));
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
    return Arrays.stream(csv.split("\r?\n"))
                 .map(row -> Arrays.asList(row.split(",", -1))) // Preserve empty cells between commas
                 .collect(Collectors.toList());
  }

  private static String exportCSV(List<List<String>> sheet) {
    StringBuilder csvBuilder = new StringBuilder();
    for (List<String> row : sheet) {
      if (csvBuilder.length() > 0) {
        csvBuilder.append("\n");
      }
      csvBuilder.append(row.stream().map(cell -> cell == null ? "" : cell).collect(Collectors.joining(",")));
    }
    return csvBuilder.toString();
  }

  private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
    return sheet.stream()
                .map(row -> Arrays.stream(indices)
                                   .boxed()
                                   .map(row::get)
                                   .collect(Collectors.toList()))
                .collect(Collectors.toList());
  }

  private static List<List<String>> filterEquals(List<List<String>> sheet, int col, String value) {
    return sheet.stream()
                .filter(row -> value.equals(row.getOrDefault(col, "")))
                .collect(Collectors.toList());
  }

  private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int col) {
    return sheet.stream()
                .filter(row -> !row.getOrDefault(col, "").isEmpty())
                .collect(Collectors.toList());
  }

  private static List<List<String>> sortBy(List<List<String>> sheet, int col) {
    Comparator<List<String>> comparator = Comparator.comparing(row -> row.getOrDefault(col, ""));
    return sheet.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
  }

  private static double sumColumn(List<List<String>> sheet, int col) {
    double sum = 0.0;
    for (List<String> row : sheet) {
      try {
        sum += Double.parseDouble(row.getOrDefault(col, "0"));
      } catch (NumberFormatException e) {
        // Ignore non-parseable values
      }
    }
    return sum;
  }
}