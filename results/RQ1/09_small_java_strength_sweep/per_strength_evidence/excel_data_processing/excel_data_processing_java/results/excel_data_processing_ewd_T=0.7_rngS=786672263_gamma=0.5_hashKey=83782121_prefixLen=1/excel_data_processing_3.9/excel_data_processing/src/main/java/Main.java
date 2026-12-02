import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Demo CSV Fixture
  private static final String DEMO_CSV_FIXTURE =
      "region,product,qty,price\n" +
      "US,Widget,3,9.99\n" +
      "EU,Widget,2,8.50\n" +
      "US,Gadget,,12.00\n" +
      "US,Widget,foo,7.25\n" +
      "APAC,Widget,5,8.00\n" +
      "US,Widget,1,";

  public static void main(String[] args) {
    demoPipeline();
  }

  public static PipelineResult demoPipeline() {
    Pipeline pipeline = new Pipeline(DEMO_CSV_FIXTURE);
    pipeline.selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
    return pipeline.run();
  }

  public static class Sheet {
    private final List<List<String>> rows;

    Sheet(List<List<String>> rows) {
      this.rows = rows;
    }

    Sheet selectColumns(int... indices) {
      List<List<String>> selectedRows = rows.stream()
                                           .map(row -> Arrays.stream(indices)
                                                            .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                                            .collect(Collectors.toList()))
                                           .collect(Collectors.toList());
      return new Sheet(selectedRows);
    }

    Sheet filterEquals(int columnIndex, String value) {
      List<List<String>> filteredRows = rows.stream()
                                            .filter(row -> columnIndex < row.size() && Objects.equals(row.get(columnIndex), value))
                                            .collect(Collectors.toList());
      return new Sheet(filteredRows);
    }

    Sheet filterNonEmpty(int columnIndex) {
      List<List<String>> filteredRows = rows.stream()
                                            .filter(row -> columnIndex < row.size() && !row.get(columnIndex).isEmpty())
                                            .collect(Collectors.toList());
      return new Sheet(filteredRows);
    }

    Sheet sortBy(int columnIndex) {
      List<List<String>> sortedRows = rows.stream()
                                         .sorted(Comparator.comparing(row -> columnIndex < row.size() ? row.get(columnIndex) : ""))
                                         .collect(Collectors.toList());
      return new Sheet(sortedRows);
    }

    double sumColumn(int columnIndex) {
      return rows.stream()
                .mapToDouble(row -> columnIndex < row.size() ? parseDouble(row.get(columnIndex)) : 0.0)
                .sum();
    }

    int getRowCount() {
      return rows.size();
    }

    String exportCSV() {
      return rows.stream()
                .map(row -> String.join(",", row))
                .collect(Collectors.joining("\n"));
    }

    private static double parseDouble(String value) {
      try {
        return Double.parseDouble(value);
      } catch (NumberFormatException e) {
        return 0.0;
      }
    }
  }

  public static class Pipeline {
    private final String csvText;
    private List<Integer> columnIndices = null;
    private List<String> filterEqualsColumnValues = null;
    private List<Integer> filterNonEmptyColumnIndices = null;
    private Integer sortByIndex = null;
    private Integer sumColumnIndex = null;

    public Pipeline(String csvText) {
      this.csvText = csvText;
    }

    public Pipeline selectColumns(int... indices) {
      this.columnIndices = Arrays.asList(indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      if (filterEqualsColumnValues == null) {
        filterEqualsColumnValues = new ArrayList<>();
      }
      for (int i = filterEqualsColumnValues.size(); i < columnIndex; i++) {
        filterEqualsColumnValues.add("");
      }
      if (columnIndex == filterEqualsColumnValues.size()) {
        filterEqualsColumnValues.add(value);
      } else {
        filterEqualsColumnValues.set(columnIndex, value);
      }
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      if (filterNonEmptyColumnIndices == null) {
        filterNonEmptyColumnIndices = new ArrayList<>();
      }
      filterNonEmptyColumnIndices.add(columnIndex);
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.sortByIndex = columnIndex;
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.sumColumnIndex = columnIndex;
      return this;
    }

    public PipelineResult run() {
      List<List<String>> parsedRows = parseCSV(csvText);
      Sheet sheet = new Sheet(parsedRows);
      if (columnIndices != null) {
        sheet = sheet.selectColumns(columnIndices.stream().mapToInt(Integer::intValue).toArray());
      }
      for (int i = 0; filterEqualsColumnValues != null && i < filterEqualsColumnValues.size(); i++) {
        if (filterEqualsColumnValues.get(i) != null) {
          sheet = sheet.filterEquals(i, filterEqualsColumnValues.get(i));
        }
      }
      for (Integer columnIndex : filterNonEmptyColumnIndices != null ? filterNonEmptyColumnIndices : Collections.emptyList()) {
        sheet = sheet.filterNonEmpty(columnIndex);
      }
      if (sortByIndex != null) {
        sheet = sheet.sortBy(sortByIndex);
      }
      double sum = sumColumnIndex != null ? sheet.sumColumn(sumColumnIndex) : 0.0;
      return new PipelineResult(sheet.getExportCSV(), sheet.getRowCount(), sum);
    }

    private List<List<String>> parseCSV(String csvText) {
      String[] lines = csvText.trim().split("(?<!\\r)\\n");
      boolean hasTrailingCR = lines.length > 0 && lines[lines.length - 1].endsWith("\\r");
      if (hasTrailingCR && "".equals(lines[lines.length - 1].replaceAll("\\r", ""))) {
        lines = Arrays.copyOfRange(lines, 0, lines.length - 1);
      }
      return Arrays.stream(lines)
                   .map(line -> Arrays.asList(line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$")))
                   .map(row -> row.stream().map(cell -> cell.replaceAll("^\"|\"$", "").replaceAll("\"\"", "\"")).collect(Collectors.toList()))
                   .collect(Collectors.toList());
    }
  }

  public static class PipelineResult {
    private final String exportCSV;
    private final int filteredCount;
    private final double aggregateSum;

    PipelineResult(String exportCSV, int filteredCount, double aggregateSum) {
      this.exportCSV = exportCSV;
      this.filteredCount = filteredCount;
      this.aggregateSum = aggregateSum;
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