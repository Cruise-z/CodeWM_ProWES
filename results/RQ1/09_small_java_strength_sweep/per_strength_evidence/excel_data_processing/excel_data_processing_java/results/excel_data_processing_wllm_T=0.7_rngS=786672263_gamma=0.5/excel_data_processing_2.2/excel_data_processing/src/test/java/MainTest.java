import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without throwing exceptions, doing I/O, or exiting the system.
        Main.main(new String[]{});
        // No assertions needed as the method should simply complete successfully.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected results based on the provided demo fixture and pipeline sequence
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot based on the provided demo fixture and pipeline sequence
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV snapshot does not match expected output");
    }
}