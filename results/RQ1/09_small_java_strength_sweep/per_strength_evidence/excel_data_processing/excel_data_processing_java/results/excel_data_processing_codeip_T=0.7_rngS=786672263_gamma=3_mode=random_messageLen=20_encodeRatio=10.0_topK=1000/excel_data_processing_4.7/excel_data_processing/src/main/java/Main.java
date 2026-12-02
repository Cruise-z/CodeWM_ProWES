import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Main {

    private static final String demoCsvFixture =
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    // A01
    public static void main(String[] args) {
        // runs a demo pipeline and does nothing else, no external IO
        demoPipeline();
    }

    // A02
    public static PipelineResult demoPipeline() {
        return new Pipeline(demoCsvFixture)
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();
    }

    // A03
    public static class Pipeline {
        private List<List<String>> sheet;
        private Integer[] selectedIndices = null;
        private List<Integer> filterEqualsColIdxAndVal = new ArrayList<>();
        private List<Integer> filterNonEmptyColIdx = new ArrayList<>();
        private Integer sortColIdx;
        private Integer aggregationColumn;
        private List<List<String>> rowsToAggregate;
        private List<List<String>> rowsToExport;

        public Pipeline(final String csvText) {
            sheet = new ArrayList<>();
            String[] lines = csvText.trim().split("(?:\\r?\\n)+");
            for (String line : lines) {
                sheet.add(Arrays.asList(line.split(",", -1))); // Preserves empty cells
            }
        }

        // A04
        public Pipeline selectColumns(Integer... indices) {
            if (selectedIndices == null) selectedIndices = indices;
            else {
                List<Integer> tmp = Arrays.asList(this.selectedIndices);
                tmp.addAll(Arrays.asList(indices));
                this.selectedIndices = tmp.toArray(new Integer[0]);
            }
            return this;
        }

        // A05
        public Pipeline filterEquals(int columnIndex, final String value) {
            if (!filterEqualsColIdxAndVal.isEmpty()) throw new UnsupportedOperationException("Only one filterEquals allowed for the same column.");
            if (columnIndex < 0) throw new IllegalArgumentException("Invalid column index");
            if (value == null) filterEqualsColIdxAndVal.addAll(Arrays.asList(columnIndex, null));
            else              filterEqualsColIdxAndVal.addAll(Arrays.asList(columnIndex, Integer.parseInt(value)));
            return this;
        }

        // A06
        public Pipeline filterNonEmpty(int columnIndex) {
            if (columnIndex < 0) throw new IllegalArgumentException("Invalid column index");
            if (selectedIndices!=null && Arrays.asList(this.selectedIndices).stream().noneMatch(i -> columnIndex==i))
                throw new UnsupportedOperationException("Cannot filter on a column which hasn't been explicitly selected yet");
            if (!filterNonEmptyColIdx.contains(columnIndex))
                this.filterNonEmptyColIdx.add(columnIndex);
            else {
                List<Integer> tmp = new ArrayList<>(this.filterNonEmptyColIdx);
                tmp.add(columnIndex);
                this.filterNonEmptyColIdx = new ArrayList<>(tmp.stream().distinct().toList());
            }
            return this;
        }

        // A07
        public Pipeline sortBy(int columnIndex) {
            if (sortColIdx != null) throw new UnsupportedOperationException("Only one sortBy column is possible");
            if (columnIndex < 0) throw new IllegalArgumentException("Invalid column index");
            if (selectedIndices!=null && Arrays.asList(this.selectedIndices).stream().noneMatch(i -> columnIndex==i))
                throw new UnsupportedOperationException("Cannot sort on a column which hasn't been explicitly selected yet");
            this.sortColIdx = columnIndex;
            return this;
        }

        // A08
        public Pipeline aggregateSum(int columnIndex) {
            if (aggregationColumn!=null&&aggregationColumn!=columnIndex)
                throw new UnsupportedOperationException("Only one aggregate column can be specified at a time");
            if (columnIndex < 0) throw new IllegalArgumentException("Invalid column index");
            if (selectedIndices!=null && Arrays.asList(this.selectedIndices).stream().noneMatch(i -> columnIndex==i))
                throw new UnsupportedOperationException("Cannot aggregate on a column which hasn't been explicitly selected yet");
            aggregationColumn = columnIndex;
            return this;
        }

        // A09
        public PipelineResult run() {
            if (selectedIndices==null){
                this.rowsToExport = this.rowsToAggregate=sheet;
            }
            else {
                this.rowsToExport = this.rowsToAggregate=
                    this.sheet
                        .stream()
                        .map(row ->
                             Arrays.asList(
                                this.selectedIndices
                                    .mapToObj(idx ->
                                        idx >= row.size() ?
                                        ""
                                        :
                                    row.get(idx))
                                .toArray(String[]::new)))
                            .collect(Collectors.toList());

            }
            if (!filterEqualsColIdxAndVal.isEmpty()) applyFilters();
            
            if (!filterNonEmptyColIdx.isEmpty())
                this.rowsToExport = this.rowsToAggregate=
                    rowsToExport.stream().filter(
                        row -> filterNonEmptyColIdx.stream().allMatch(idx ->
                                                        idx< row.size()&&!row.get(idx).trim().isEmpty())).toList();

            if(sortColIdx != null) 
               rowsToExport = rowsToAggregate=
                    rowsToExport.stream().sorted(Comparator.comparing(
                        row -> (row.size()>sortColIdx? row.get(sortColIdx): "")))
                            .collect(Collectors.toList());

           if(aggregationColumn!=null){
                Double result=
                    rowsToAggregate.stream().mapToDouble(row ->
                         row.size() > aggregationColumn?
                            tryParseDouble(row.get(aggregationColumn)).orElse(0.0):
                            0.0).sum();
              return new PipelineResult(result);
            }
           
          return new PipelineResult();

        }

       // Helper to apply equality filter 
       void applyFilters(){
            for(int i=0;i<filterEqualsColIdxAndVal.size()-1;){
                Integer colIdx=(Integer)filterEqualsColIdxAndVal.get(i++);
                Integer val=filterEqualsColIdxAndVal.get(i++)==null?
                            "".compareTo(""):filterEqualsColIdxAndVal.get(--i);
                this.rowsToExport = this.rowsToAggregate=
                    rowsToExport.stream().filter(
                        row->
                            row.size()>colIdx && row.get(colIdx).compareTo(val)==0).toList();

            }
        }


        // Helper to try parse a string into a double, return Optional.empty() when parsing fail
       java.util.Optional<Double> tryParseDouble(String val){
           if(val==null)return java.util.Optional.of(0.0);
           if(val.strip().matches("\\d+(\\.\\d+)?")) return java.util.Optional.of(Double.parseDouble(val));
           else return java.util.Optional.of(0.0);
       }

       // A10, A11, A12 
        public static class PipelineResult{
            Double aggregationResult=0.0;  
            Integer filteredCount=0;  
            String formattedResult="";
            PipelineResult(Double aggregationResult){
                this.filteredCount=Main.this.rowsToExport.size();
                this.aggregationResult= aggregationResult;  
                this.formattedResult= 
                        rowsToExport.stream().map(row->String.join(",",row)).collect(Collectors.joining("\n"));

            }
            PipelineResult(){
                this.filteredCount=Main.this.rowsToExport.size();
                 this.formattedResult= 
                        rowsToExport.stream().map(row->String.join(",",row)).collect(Collectors.joining("\n"));

            }

            public int getFilteredCount() {return this.filteredCount;}
   
            public Double getAggregateSum(){ return this.aggregationResult; }

            public String getExportCSV(){ return this.formattedResult; } 


        }


     }

}