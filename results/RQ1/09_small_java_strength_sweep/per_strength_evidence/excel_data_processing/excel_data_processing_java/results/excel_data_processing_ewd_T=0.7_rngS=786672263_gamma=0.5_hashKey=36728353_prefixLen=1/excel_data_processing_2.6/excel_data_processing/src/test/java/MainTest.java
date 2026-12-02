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
        Main.PipelineResult result = Main.demoPipeline();
        
        // Check filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count does not match expected value");
        
        // Check aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum does not match expected value");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Check CSV snapshot
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV does not match expected value");
    }
}