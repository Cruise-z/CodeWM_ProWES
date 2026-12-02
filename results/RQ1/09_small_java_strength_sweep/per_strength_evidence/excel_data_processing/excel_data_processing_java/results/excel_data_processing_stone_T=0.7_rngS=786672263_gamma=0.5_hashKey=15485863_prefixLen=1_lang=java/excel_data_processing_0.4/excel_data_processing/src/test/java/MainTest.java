import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any exceptions
        // or side effects like external IO or System.exit.
        Main.main(new String[0]);
        // No assertions needed as the method should simply return without issues.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test verifies that the demo pipeline returns a deterministic
        // filtered count and aggregate sum as expected.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot exported from the demo pipeline
        // matches the expected deterministic output.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}