import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without any issues
        Main.main(new String[] {});
        // No assertion is needed as the method should return normally without exceptions or side effects
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filteredCount and aggregateSum from demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the exported CSV snapshot from demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV snapshot does not match the expected output");
    }
}