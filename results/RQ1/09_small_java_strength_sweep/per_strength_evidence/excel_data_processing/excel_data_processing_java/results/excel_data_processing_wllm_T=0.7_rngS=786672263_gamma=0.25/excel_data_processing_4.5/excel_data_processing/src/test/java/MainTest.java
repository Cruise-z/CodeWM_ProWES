
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main does not throw any exception and completes successfully.
        // It does not produce any external IO or call System.exit, so we do not need to check for it.
        Main.main(new String[]{});
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "filteredCount should match expected count.");
        
        // Verify the aggregate sum is calculated correctly
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should match expected total.");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV snapshot matches the expected output
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected output.");
    }
    
    @Test
    void testCustomPipelineWithNoSelectionFiltersAndSort() {
        String customCsvFixture = 
            "id,name,value\n" +
            "1,Alice,15.25\n" +
            "2,Bob,\n" +
            "3,Charlie,22.75";

        Main.Pipeline pipeline = new Main.Pipeline(customCsvFixture);
        Main.PipelineResult result = pipeline
            .filterNonEmpty(2)
            .sortBy(2)
            .run();
        
        // Verify no column selection means we retain all columns
        String expectedCSV = "id,name,value\n1,Alice,15.25\n3,Charlie,22.75";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected output.");
        
        // Verify no aggregation configuration results in a sum of 0.0
        assertEquals(0.0, result.getAggregateSum(), "Aggregate sum should be 0.0 when not configured.");
        
        // Verify the filtered count is as expected
        assertEquals(2, result.getFilteredCount(), "filteredCount should match expected count.");
    }
}