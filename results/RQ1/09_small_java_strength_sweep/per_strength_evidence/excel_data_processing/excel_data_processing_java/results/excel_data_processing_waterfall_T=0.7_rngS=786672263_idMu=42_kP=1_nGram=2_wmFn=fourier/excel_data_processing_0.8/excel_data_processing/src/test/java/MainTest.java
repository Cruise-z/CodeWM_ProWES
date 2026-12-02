import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without throwing exceptions or performing IO.
        Main.main(new String[0]);
        // No assertion needed as the absence of exceptions is sufficient.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns a PipelineResult with expected filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the demoPipeline() method returns a PipelineResult with an expected CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}