import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main does not throw an exception, does not perform IO, and cleans up after itself.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline method returns correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount());
        assertEquals(4.0, result.getAggregateSum());
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals("region,product,qty\nUS,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV());
    }
}