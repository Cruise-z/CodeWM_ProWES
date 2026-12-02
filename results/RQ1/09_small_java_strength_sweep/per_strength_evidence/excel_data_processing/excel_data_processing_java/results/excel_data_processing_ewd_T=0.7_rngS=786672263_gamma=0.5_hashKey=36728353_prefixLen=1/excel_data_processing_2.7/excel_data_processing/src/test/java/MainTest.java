import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running the main method should not throw any exceptions and return normally
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Check that the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Check that the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Check that the export CSV matches the expected deterministic CSV string
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Export CSV should match the expected deterministic CSV string");
    }
}