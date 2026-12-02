import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // Since we are just checking that the entry point runs without errors, we don't need to assert anything specific here.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0 exactly");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV snapshot does not match expected");
    }
}