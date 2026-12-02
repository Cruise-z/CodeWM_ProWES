import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns without throwing, no external IO or System.exit
        Main.main(new String[]{});
        // No assertion needed as the absence of exceptions implies normal return
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that demoPipeline() returns a PipelineResult with correct filteredCount and aggregateSum
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that demoPipeline() returns a PipelineResult with the correct CSV snapshot
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Export CSV should match expected snapshot");
    }
}