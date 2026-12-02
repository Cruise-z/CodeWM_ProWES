import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without errors, external IO, or System.exit
        Main.main(new String[]{});
        // No assertions needed as the method should just return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test verifies the deterministic counts and sum produced by demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();

        // Verify filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Verify aggregate sum
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test verifies the CSV snapshot produced by demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();

        // Verify CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}