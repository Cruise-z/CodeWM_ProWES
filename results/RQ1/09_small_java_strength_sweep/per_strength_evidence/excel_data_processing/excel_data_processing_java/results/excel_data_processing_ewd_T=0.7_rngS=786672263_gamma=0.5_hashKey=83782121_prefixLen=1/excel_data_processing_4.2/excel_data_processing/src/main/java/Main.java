import java.util.*;
import java.util.stream.Collectors;

class Main {

  // Public static methods from Public API Contract
  public static void main(String[] args) {
    demoPipeline();
  }

  public static Main.PipelineResult demoPipeline() {
    String demoCsvFixture = "region,product,qty,price\n" +
                           "US,Widget,3,9.99\n" +
                           "EU,Widget,2,8.50\n" +
                           "US,Gadget,,12.00\n" +
                           "US,Widget,foo,7.25\n" +
                           "APAC,Widget,5,8.00\n" +
                           "US,Widget,1,";
    Pipeline pipeline = new Pipeline(demoCsvFixture)
                          .selectColumns(0, 1, 2)
                          .filterEquals(0, "US")
                          .filterEquals(1, "Widget")
                          .filterNonEmpty(2)
                          .sortBy(2)
                          .aggregateSum(2);
    return pipeline.run();
  }


  // Nested Pipeline Class
  public static class Pipeline {
    private List<List<String>> rows;
    private Optional<Integer> aggregateSumIndex = Optional.empty();

    public Pipeline(String csvText) {
      this.rows = parseCSV(csvText);
    }

    public Pipeline selectColumns(int... indices) {
      this.rows = rows.stream()
                    .map(row -> Arrays.stream(indices)
                                      .mapToObj(i -> i < row.size() ? row.get(i) : "")
                                      .collect(Collectors.toList()))
                    .collect(Collectors.toList());
      return this;
    }

    public Pipeline filterEquals(int columnIndex, String value) {
      this.rows = rows.stream()
                    .filter(row -> value.equals(row.size() > columnIndex ? row.get(columnIndex) : ""))
                    .collect(Collectors.toList());
      return this;
    }

    public Pipeline filterNonEmpty(int columnIndex) {
      this.rows = rows.stream()
                    .filter(row -> !".".equals(row.size() > columnIndex ? row.get(columnIndex) : ""))
                    .collect(Collectors.toList());
      return this;
    }

    public Pipeline sortBy(int columnIndex) {
      this.rows.sort((r1, r2) -> {
        String v1 = columnIndex < r1.size() ? r1.get(columnIndex) : "";
        String v2 = columnIndex < r2.size() ? r2.get(columnIndex) : "";
        return v1.compareTo(v2);
      });
      return this;
    }

    public Pipeline aggregateSum(int columnIndex) {
      this.aggregateSumIndex = Optional.of(columnIndex);
      return this;
    }

    public PipelineResult run() {
      int filteredCount = rows.size();
      double aggregateSum = aggregateSumIndex.isPresent() ? sumColumn(this.rows, aggregateSumIndex.get()) : 0.0;
      String exportCSV = exportCSV(rows);
      return new PipelineResult(filteredCount, aggregateSum, exportCSV);
    }


    // Private Helper Methods for Parsing, Filtering, Sorting and Summing
    private List<List<String>> parseCSV(String csvText) {
      return Arrays.stream(csvText.trim().split("\r?\n"))
                 .skip(1)
                 .map(line -> Arrays.asList(line.split(",", -1))) // preserve empty cells between commas and handle trailing commas
                 .collect(Collectors.toList());
    }

    private String exportCSV(List<List<String>> sheet) {
      StringBuilder sb = new StringBuilder();
      for (List<String> row : sheet) {
        if (sb.length() > 0) {
          sb.append('\n');
        }
        String rowContent = row.stream()
                                .reduce("", (a,b) -> a + "," + b)
                                .substring(1);
        sb.append(rowContent);
      }
      return sb.toString();
    }


    private double sumColumn(List<List<String>> sheet, int columnIndex) {
      double sum = 0.0;
      for (List<String> row : sheet) {
        try {
          if (row.size() > columnIndex && !row.get(columnIndex).isEmpty()) {
            sum += Double.parseDouble(row.get(columnIndex));
          }
        } catch (NumberFormatException e) {
          // Ignore non-parseable values
        }
      }
      return sum;
    }
  }


  // Nested PipelineResult Class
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