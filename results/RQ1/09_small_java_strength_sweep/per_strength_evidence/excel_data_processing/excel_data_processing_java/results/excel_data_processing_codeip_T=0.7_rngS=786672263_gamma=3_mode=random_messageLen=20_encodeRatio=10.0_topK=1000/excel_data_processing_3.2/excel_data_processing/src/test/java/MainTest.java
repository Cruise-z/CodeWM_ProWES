
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // A01
        Main.main(new String[]{});
        // This test checks that the main method completes normally without throwing
        // an exception, doing IO, or using System.exit. Since there is no output or side effect
        // asserted here, we implicitly trust the method adheres to the protocol.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // A02, A10, A11
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Filtered count should match.");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should match.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // A02, A12
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV snapshot should match.");
    }
}