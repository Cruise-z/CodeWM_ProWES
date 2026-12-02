import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call Main.main with empty args; no exceptions expected
        Main.main(new String[]{});
        // Since no external IO or System.exit is allowed, we just assert no exceptions are thrown
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Call the demo pipeline and verify the filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Call the demo pipeline and verify the exported CSV snapshot
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "Exported CSV snapshot does not match expected");
    }
}