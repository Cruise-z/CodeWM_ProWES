import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions and does not perform external IO.
        // Since the method is specified not to print anything or exit the program, we simply call it.
        Main.main(new String[0]);
        // No assertions needed as the absence of exceptions indicates success.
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
        // This test checks that the demoPipeline() method returns the correct CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the export CSV matches the expected output
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Export CSV should match expected output");
    }
}