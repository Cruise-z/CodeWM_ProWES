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
      for (int index : filterNonEmptyColIndices) {
        if (row.get(index).isEmpty()) {
          return false;
        }
      }
      return true;
    }
  }


  // Nested PipelineResult class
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


  // Private utility methods
  private static List<List<String>> parseCSV(String csv) {
    List<List<String>> result = new LinkedList<>();
    for (String line : csv.split("\\r?\\n")) {
      result.add(Arrays.asList(line.split(",")));
    }
    if (result.get(result.size() - 1).isEmpty()) {
      result.remove(result.size() - 1);
    }
    return result;
  }

  private static String exportCSV(List<List<String>> sheet) {
    StringBuilder csvBuilder = new StringBuilder();
    for (List<String> row : sheet) {
      for (int i = 0; i < row.size(); ++i) {
        if (i != 0) {
          csvBuilder.append(",");
        }
        csvBuilder.append(row.get(i));
      }
      csvBuilder.append("\n");
    }
    if (csvBuilder.length() > 0 && csvBuilder.charAt(csvBuilder.length() - 1) == '\n') {
      csvBuilder.setLength(csvBuilder.length() - 1);
    }
    return csvBuilder.toString();
  }

  private static List<List<String>> selectColumns(List<List<String>> sheet, int[] indices) {
    List<List<String>> result = new LinkedList<>();
    for (List<String> row : sheet) {
      result.add(Arrays.stream(indices).mapToObj(row::get).collect(Collectors.toList()));
    }
    return result;
  }

  private static List<List<String>> filterEquals(List<List<String>> sheet, int columnIndex, String value) {
    return sheet.stream()
            .filter(row -> value.equals(row.get(columnIndex)))
            .collect(Collectors.toList());
  }

  private static List<List<String>> filterNonEmpty(List<List<String>> sheet, int columnIndex) {
    return sheet.stream()
            .filter(row -> !row.get(columnIndex).isEmpty())
            .collect(Collectors.toList());
  }

  private static List<List<String>> sortBy(List<List<String>> sheet, int columnIndex) {
    return sheet.stream()
            .sorted(Comparator.comparing(row -> row.get(columnIndex)))
            .collect(Collectors.toList());
  }

  private static double sumColumn(List<List<String>> sheet, int columnIndex) {
    double sum = 0.0;
    for (List<String> row : sheet) {
      try {
        sum += Double.parseDouble(row.get(columnIndex));
      } catch (NumberFormatException e) {
        // Ignore non-parseable values
      }
    }
    return sum;
  }
}