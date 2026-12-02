
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without exceptions
        Main.main(new String[0]);
        // If no exception is thrown, the test passes
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Assert that the filtered count and aggregate sum are as expected
        assertEquals(3, result.getFilteredCount());
        assertEquals(4.0, result.getAggregateSum());
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Assert that the exported CSV matches the expected output
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV());
    }
}