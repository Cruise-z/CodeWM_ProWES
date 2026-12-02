import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't return anything and we're testing for no exceptions, 
        // no additional assertions are needed.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected results based on the defined pipeline:
        // Filtered rows: [US,Widget,1], [US,Widget,3], [US,Widget,foo]
        // filteredCount = 3
        // aggregateSum = 4.0 (1 + 3; "foo" is skipped)
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV snapshot:
        // "US,Widget,1\nUS,Widget,3\nUS,Widget,foo"
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected value");
    }
}