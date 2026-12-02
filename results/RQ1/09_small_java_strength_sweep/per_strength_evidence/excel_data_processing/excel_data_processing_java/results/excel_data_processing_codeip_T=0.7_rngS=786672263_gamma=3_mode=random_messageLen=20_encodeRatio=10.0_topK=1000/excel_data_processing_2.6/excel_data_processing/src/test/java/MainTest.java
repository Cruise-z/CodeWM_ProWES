import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // This test checks for normal execution and no exceptions; no assertion needed
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Execute the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count
        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");

        // Verify the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Execute the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Verify the exported CSV matches the expected snapshot
        assertEquals(expectedCSV, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}