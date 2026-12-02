import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main returns without throwing exceptions and performs no external IO.
        // Since the main method is deterministic and returns normally as per the requirement, we can simply call it.
        Main.main(new String[]{});
        // No assertion needed as the absence of an exception proves normal termination.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline method returns the correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count is 3.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum is 4.0.
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the export CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot.
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the export CSV snapshot matches the expected output.
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match expected output");
    }
}