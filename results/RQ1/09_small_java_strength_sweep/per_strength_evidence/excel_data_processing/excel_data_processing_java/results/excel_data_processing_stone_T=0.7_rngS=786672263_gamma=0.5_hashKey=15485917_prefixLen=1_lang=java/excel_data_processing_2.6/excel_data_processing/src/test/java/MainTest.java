import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // Since we are testing that the entry point returns normally without external IO, we just invoke main.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV snapshot does not match expected");
    }
}