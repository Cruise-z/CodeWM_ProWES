import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes execution without errors or external I/O
        Main.main(new String[0]);
        // No assertions needed as the method should return normally without exceptions
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test verifies the filtered count and aggregate sum from demoPipeline
        Main.PipelineResult result = Main.demoPipeline();
        
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test asserts the CSV snapshot from demoPipeline matches the expected output
        Main.PipelineResult result = Main.demoPipeline();
        
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected snapshot");
    }
}