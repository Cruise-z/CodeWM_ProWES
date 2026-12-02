import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.DoubleSupplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

## src/main/java/Main.java
public class Main {

  private final String demoCsvFixture =
      "\"region\",\"product\",\"qty\",\"price\"\n"
          + "\"US\",\"Widget\",\"3\",\"9.99\"\n"
          + "\"EU\",\"Widget\",\"2\",\"8.50\"\n"
          + "\"US\",\"Gadget\",\"\",\"12.00\"\n"
          + "\"US\",\"Widget\",\"foo\",\"7.25\"\n"
          + "\"APAC\",\"Widget\",\"5\",\"8.00\"\n"
          + "\"US\",\"Widget\",\"1\",\"\"";

  ## Public API
  ## A01
  public static void main(String[] args) {}

  ## A02
  public static PipelineResult demoPipeline() {
    Main.Pipeline pipeline =
        new Main.Pipeline(demoInstance().demoCsvFixture)
            .selectColumns(0, 1, 2)
            .filterEquals(0, "US")
            .filterEquals(1, "Widget")
            .filterNonEmpty(2)
            .sortBy(2)
            .aggregateSum(2);
    return pipeline.run();
  }

  private static Main demoInstance() { return new Main(); }

  ## Nested Class
  ## Pipeline class
  ## A03
  public class Pipeline {
    
    private List<List<String>> sheet;
    private DoubleSupplier sumSupplier;
    private Integer aggregateColIdx = null;

    ## A03
    public Pipeline(String csvText) { this.sheet = parseCSV(csvText); }

    ## A04
    public Pipeline selectColumns(int ...indices) {
      final var selectedColumns = indices;
      var newSheet = sheet.stream()
          .map(row -> {
            List<String> newRow = new ArrayList<>();
            for (int index : selectedColumns) {
              if (index < row.size()) {
                newRow.add(row.get(index));
              } else {
                throw new IndexOutOfBoundsException(
                    "Invalid index " + index + ". Row has only " + row.size() +
                        " columns."
                );
              }
            }
            return newRow;
          })
          .collect(Collectors.toCollection(ArrayList::new));
      this.sheet = newSheet;
      return this;
    }

    ## A05
    public Pipeline filterEquals(int columnIndex, String value) { this.sheet =
        sheet.parallelStream().filter(row -> 
            columnIndex >= 0 && columnIndex < row.size() && 
            value.equals(row.get(columnIndex))).collect(Collectors.toCollection(ArrayList::new)); 
      return this;
    }

    ## A06
    public Pipeline filterNonEmpty(int columnIndex) { this.sheet =
        sheet.parallelStream().filter(row -> 
            columnIndex >= 0 && columnIndex < row.size() && 
            !"".equals(row.get(columnIndex))).collect(Collectors.toCollection(ArrayList::new)); 
      return this;
    }

    ## A07
    public Pipeline sortBy(int columnIndex) { this.sheet.sort(comparingBy(columnIndex)); return
    this;
    }

    private Comparator<List<String>> comparingBy(int index) { return Comparator.comparing((List<String>
        row) -> index < row.size() ? row.get(index): "").thenComparing((List<String>) -> ""); }

    ## A08
    public Pipeline aggregateSum(int columnIndex) { this.aggregateColIdx = columnIndex;
    sumSupplier = () -> sheet.parallelStream().mapToDouble((row) -> {
      double sum = 0.0d;
      try {
        if (!row.get(columnIndex).equals("")) 
          sum += Double.parseDouble(row.get(columnIndex).strip());
        } catch (NumberFormatException ignored) {}
      return sum; }).sum(); 
      return this;
    }    

    ## A09
    public PipelineResult run() { int size = sheet.size();
    DoubleSupplier sum = () -> 0.0d;
    if (this.sumSupplier != null)
      sum = this.sumSupplier;
    String result = exportCSV(this.sheet);
    var pipelineResult = new PipelineResult(result, size, sum.getAsDouble()); 
      return pipelineResult; }

  ## Nested Class
    ## PipelineResult class
    ## A12 
    public class PipelineResult {

      final String exportCSV;
      final Integer count;
      final Double aggregateSum;

      ## A12 
      protected PipelineResult(String result, int size, double sum) { this.exportCSV =
            result.strip();
        this.count = size;
        this.aggregateSum = sum; }

      ## A10
      public int getFilteredCount() { return count; }

      ## A11
      public double getAggregateSum() { return (this.aggregateColIdx != null)? aggregateSum :
          0.0; }

      ## A12 
      public String getExportCSV() { return exportCSV; }

    } 
  }


  private List<List<String>> parseCSV(String csv) { return Arrays
    .stream(csv.replaceAll("[\\n]+", "\\n").split("\\r?\\n"))
    .map(line -> 
      line.startsWith("\"") && line.endsWith("\"") ? line.replace("\"", "") : line )
    .map(line -> line.split("\",\"", -1))
    .map(Arrays::asList).collect(Collectors.toCollection(ArrayList::new)); }

  private String exportCSV(List<List<String>> sheet) { return sheet
    .stream().map(list-> String
    .join("",Stream.iterate(0,i -> i+1).limit(list.size()).map(idx->idx==list.size()-1?
        list.get(idx): list.get(idx) + ",").collect(Collectors.joining())))
    .reduce("", String :: concat);
  }
}