
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main does not throw any exception and completes successfully.
        // It does not produce any external IO or call System.exit, so we do not need to check for it.
        Main.main(new String[0]);
        // If we reach this point, main has executed without exceptions.
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and aggregate sum returned by the demo pipeline.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should match expected output.");
        
        // Verify the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should match expected output.");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot from the demo pipeline matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV snapshot is as expected
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Exported CSV snapshot should match expected output.");
    }
    
    @Test
    void testInvalidAggregation() {
        // This test ensures that the pipeline handles invalid numeric values gracefully and does not break during aggregation.
        Main.PipelineResult result = new Main.Pipeline(Main.demoCsvFixture)
                .selectColumns(2, 3)
                .filterEquals(2, "foo")
                .sortBy(2)
                .aggregateSum(3)
                .run();
        
        // Verify the filtered count is as expected
        assertEquals(2, result.getFilteredCount(), "Filtered count should match expected output.");
        
        // Verify the aggregate sum is as expected (ignoring the non-numeric value in "foo")
        assertEquals(7.25, result.getAggregateSum(), "Aggregate sum should match expected output.");
    }
}