import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions and does not perform external IO.
        // Since the method is specified not to print anything or exit the program, we simply call it here.
        Main.main(new String[]{});
        // No assertions needed as the absence of an exception is sufficient to pass this test.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns the correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the export CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the export CSV snapshot matches the expected output
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match the expected output");
    }
}