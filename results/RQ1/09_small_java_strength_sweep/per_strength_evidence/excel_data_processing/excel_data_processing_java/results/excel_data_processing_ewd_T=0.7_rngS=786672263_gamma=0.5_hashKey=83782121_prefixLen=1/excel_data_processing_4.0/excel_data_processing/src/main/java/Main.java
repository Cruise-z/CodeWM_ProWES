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
      this.csvText = Objects.requireNonNull(csvText);
    }

    public Pipeline selectColumns(int... indices) {
      this.columnIndices = List.of(indices);
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      if (filterEqualsColumnValues == null) {
        filterEqualsColumnValues = new ArrayList<>();
      }
      for (int i = filterEqualsColumnValues.size(); i < columnIndex; i++) {
        filterEqualsColumnValues.add("");
      }
      if (filterEqualsColumnValues.size() <= columnIndex) {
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
      List<String> lines = Arrays.asList(csvText.trim().split("(?<!\\r)\\n"));

      // Parse CSV into rows (ignoring trailing empty line)
      List<List<String>> parsedRows = lines.stream()
                                           .skip(1)
                                           .limit(Math.max(0, lines.size() - 1 - 1)) // skip last line if empty
                                           .map(line -> Arrays.asList(line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$")))
                                           .collect(Collectors.toList());

      // Apply selected pipeline operations
      Sheet sheet = new Sheet(parsedRows);
      if (columnIndices != null) {
        sheet = sheet.selectColumns(Ints.toArray(columnIndices));
      }
      if (filterEqualsColumnValues != null) {
        for (int i = 0; i < filterEqualsColumnValues.size(); i++) {
          if (filterEqualsColumnValues.get(i) != null) {
            sheet = sheet.filterEquals(i, filterEqualsColumnValues.get(i));
          }
        }
      }
      if (filterNonEmptyColumnIndices != null) {
        filterNonEmptyColumnIndices.forEach(sheet::filterNonEmpty);
      }
      if (sortByIndex != null) {
        sheet = sheet.sortBy(sortByIndex);
      }
      double sumValue = sumColumnIndex != null ? sheet.sumColumn(sumColumnIndex) : 0;

      // Capture result snapshot for reporting
      int filteredRowCount = sheet.getRowCount();
      String exportCSVSnapshot = sheet.exportCSV();

      return new PipelineResult(filteredRowCount, sumValue, exportCSVSnapshot);
    }
  }

  public static class PipelineResult {
    private final int filteredRowCount;
    private final double sumValue;
    private final String exportCSVSnapshot;

    PipelineResult(int rowCount, double sumValue, String exportCSVSnapshot) {
      this.filteredRowCount = rowCount;
      this.sumValue = sumValue;
      this.exportCSVSnapshot = exportCSVSnapshot;
    }

    public int getFilteredCount() {
      return this.filteredRowCount;
    }

    public double getAggregateSum() {
      return this.sumValue;
    }

    public String getExportCSV() {
      return this.exportCSVSnapshot;
    }
  }
}

// Helper utilities for converting lists of Integer objects into int arrays
class Ints {
    static int[] toArray(List<Integer> list) {
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}