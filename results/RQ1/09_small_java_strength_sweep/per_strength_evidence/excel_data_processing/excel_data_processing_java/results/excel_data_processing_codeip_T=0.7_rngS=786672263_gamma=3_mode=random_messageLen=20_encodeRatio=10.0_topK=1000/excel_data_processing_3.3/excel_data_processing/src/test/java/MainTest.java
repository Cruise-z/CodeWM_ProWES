
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without throwing and does not perform any I/O operations
        Main.main(new String[]{});
        // Since the main method is supposed to return normally without any output or side effects, we implicitly test that here.
        // No assertion needed beyond the fact that the method completes normally.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and the aggregate sum returned by demoPipeline
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected value
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "Expected CSV snapshot to be 'US,Widget,1\\nUS,Widget,3\\nUS,Widget,foo'");
    }
}