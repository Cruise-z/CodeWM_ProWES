import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions or performing external IO
        Main.main(new String[0]);
        // If main() throws an exception, the test will fail automatically
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns correct filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot matches the expected output
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "CSV snapshot should match the expected output");
    }
}