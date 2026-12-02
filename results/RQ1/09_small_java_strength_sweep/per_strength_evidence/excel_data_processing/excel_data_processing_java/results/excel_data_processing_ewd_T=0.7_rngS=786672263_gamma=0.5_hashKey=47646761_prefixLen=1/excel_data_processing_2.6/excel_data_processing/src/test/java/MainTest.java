
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without exceptions
        Main.main(new String[0]);
        // If no exception is thrown, the test passes
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Assert that the filtered count and aggregate sum are as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Assert that the exported CSV matches the expected snapshot
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot does not match the expected output");
    }
}