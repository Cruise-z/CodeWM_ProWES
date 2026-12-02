import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main returns without throwing exceptions and leaves no side effects.
        Main.main(new String[]{});
        // Since there's no output or state change to check, passing through means success.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline method returns the correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3.");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test ensures that the exported CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "CSV snapshot should match expected output.");
    }
}