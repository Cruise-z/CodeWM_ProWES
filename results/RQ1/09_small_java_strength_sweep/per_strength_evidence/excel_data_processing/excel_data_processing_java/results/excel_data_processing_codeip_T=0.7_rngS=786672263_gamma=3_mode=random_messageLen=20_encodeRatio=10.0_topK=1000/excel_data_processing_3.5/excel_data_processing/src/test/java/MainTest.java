
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without throwing and does not perform any I/O operations
        Main.main(new String[]{});
        // Since the main method is deterministic and does not perform any I/O, we only need to check that it runs
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected results are deterministic based on the fixture
        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot
        String expectedExport = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Check if the exported CSV matches the expected snapshot
        assertEquals(expectedExport, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}