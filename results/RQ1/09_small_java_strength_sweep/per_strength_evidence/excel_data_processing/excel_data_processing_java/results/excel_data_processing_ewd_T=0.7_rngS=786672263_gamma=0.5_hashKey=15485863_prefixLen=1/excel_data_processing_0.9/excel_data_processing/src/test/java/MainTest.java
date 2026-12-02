import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any exceptions or external IO
        Main.main(new String[0]);
        // No assertions needed as the method should return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns a PipelineResult with the correct filteredCount and aggregateSum
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot returned by demoPipeline() matches the expected output
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected output");
    }
}