import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be deterministic and exactly 3.");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be deterministic and exactly 4.0.");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSVSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSVSnapshot, result.getExportCSV(), "Export CSV should match the deterministic and exact expected snapshot.");
    }
}