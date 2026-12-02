
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main does not throw an exception
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals("region,product,qty\nUS,Widget,1\nUS,Widget,3\nUS,Widget,foo", 
                     result.getExportCSV(), 
                     "export CSV snapshot does not match expected output");
    }
}