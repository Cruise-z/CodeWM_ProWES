import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        result = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[0]); // This should return normally without any side effects
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "Exported CSV should match the expected deterministic snapshot");
    }
}