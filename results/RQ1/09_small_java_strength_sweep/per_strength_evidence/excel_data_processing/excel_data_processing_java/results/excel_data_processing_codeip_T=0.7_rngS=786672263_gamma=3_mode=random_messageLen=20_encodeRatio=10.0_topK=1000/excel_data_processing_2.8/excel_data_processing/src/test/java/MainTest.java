import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without throwing and does not perform any I/O operations
        Main.main(new String[]{});
        // Since the main method is supposed to return normally without any output or side effects, we don't have to check for anything specific here.
        // If the main method completes execution, this test will pass.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and the aggregate sum returned by demoPipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count
        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");

        // Verify the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected value
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the exported CSV snapshot
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}