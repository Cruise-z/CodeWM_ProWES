import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without throwing exceptions or performing IO.
        // Since the main method is deterministic and does not perform IO, we can simply call it.
        Main.main(new String[0]);
        // No assertion needed as the absence of an exception is the desired outcome.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test verifies the deterministic behavior of the demoPipeline method.
        // It checks the filtered count and the aggregate sum of the pipeline result.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test verifies the deterministic CSV output of the demoPipeline method.
        // It checks that the exported CSV matches the expected string snapshot.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "CSV snapshot does not match expected output");
    }
}