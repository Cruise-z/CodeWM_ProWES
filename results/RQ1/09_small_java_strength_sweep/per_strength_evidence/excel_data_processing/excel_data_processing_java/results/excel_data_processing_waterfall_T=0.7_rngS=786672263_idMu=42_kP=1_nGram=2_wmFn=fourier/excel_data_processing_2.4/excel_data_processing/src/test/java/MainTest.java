import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions and exits normally.
        // Since there is no external IO or System.exit, we simply call the method.
        Main.main(new String[0]);
        // No assertions needed as the absence of exceptions indicates normal return.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the deterministic results of the demo pipeline regarding filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count is 3.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum is 4.0.
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected deterministic CSV.
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot.
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the export CSV matches the expected snapshot.
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match the expected output");
    }
}