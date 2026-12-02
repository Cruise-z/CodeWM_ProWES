import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // A01
        Main.main(new String[]{});
        // This test checks that the main method completes normally without throwing exceptions.
        // Since the main method is deterministic and does not perform any I/O operations, we do not expect any side effects.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // A02, A10, A11
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // A02, A12
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Expected export CSV snapshot to match");
    }
}