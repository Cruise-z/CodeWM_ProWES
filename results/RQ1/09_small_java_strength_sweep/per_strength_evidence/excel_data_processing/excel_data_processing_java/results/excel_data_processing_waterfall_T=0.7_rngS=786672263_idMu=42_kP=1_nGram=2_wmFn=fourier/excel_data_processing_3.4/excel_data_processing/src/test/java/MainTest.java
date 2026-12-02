import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() runs without throwing exceptions and exits normally.
        // Since there is no external IO or System.exit, we simply call the method.
        Main.main(new String[0]);
        // No assertions needed as the absence of exceptions confirms normal return.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns correct filteredCount and aggregateSum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filteredCount is 3.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregateSum is 4.0.
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the demoPipeline() method returns the correct CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot.
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the exportCSV matches the expected snapshot.
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match expected output");
    }
}