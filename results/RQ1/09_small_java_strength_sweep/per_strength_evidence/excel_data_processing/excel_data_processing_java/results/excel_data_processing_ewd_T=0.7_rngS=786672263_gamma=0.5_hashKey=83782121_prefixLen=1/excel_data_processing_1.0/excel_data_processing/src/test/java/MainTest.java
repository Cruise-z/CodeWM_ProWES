import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method
        Main.main(new String[]{});
        // No assertions needed as the main method should return normally without external IO or System.exit
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the CSV snapshot matches the expected value
        assertEquals(expectedCSV, result.getExportCSV(), "CSV snapshot should match the expected value");
    }
}