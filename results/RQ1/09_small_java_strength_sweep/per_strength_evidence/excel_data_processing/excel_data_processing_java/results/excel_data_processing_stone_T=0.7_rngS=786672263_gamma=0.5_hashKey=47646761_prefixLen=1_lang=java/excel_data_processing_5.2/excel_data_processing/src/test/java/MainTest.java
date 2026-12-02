import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main should return normally without exceptions", e);
        }
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount());
        assertEquals(4.0, result.getAggregateSum());
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV());
    }
}