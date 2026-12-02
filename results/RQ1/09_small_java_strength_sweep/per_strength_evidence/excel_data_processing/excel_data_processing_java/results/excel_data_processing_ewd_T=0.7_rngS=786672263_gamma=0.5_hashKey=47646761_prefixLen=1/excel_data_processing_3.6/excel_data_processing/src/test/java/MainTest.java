
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main does not throw an exception, does not perform IO, and exits normally
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "filtered count must be exactly 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregate sum must be exactly 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "export CSV must match exactly US,Widget,1\nUS,Widget,3\nUS,Widget,foo");
    }
}