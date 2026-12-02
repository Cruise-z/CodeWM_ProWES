import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions or performing external IO
        Main.main(new String[0]);
        // If main() completes normally without exceptions, the test passes implicitly
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demo pipeline returns the correct filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();

        // Expected filtered count after applying all filters
        int expectedFilteredCount = 3;

        // Expected aggregate sum after summing the specified column
        double expectedAggregateSum = 4.0;

        assertEquals(expectedFilteredCount, result.getFilteredCount(), "Filtered count does not match expected value");
        assertEquals(expectedAggregateSum, result.getAggregateSum(), "Aggregate sum does not match expected value");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot matches the expected output
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot after processing
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot does not match expected value");
    }
}