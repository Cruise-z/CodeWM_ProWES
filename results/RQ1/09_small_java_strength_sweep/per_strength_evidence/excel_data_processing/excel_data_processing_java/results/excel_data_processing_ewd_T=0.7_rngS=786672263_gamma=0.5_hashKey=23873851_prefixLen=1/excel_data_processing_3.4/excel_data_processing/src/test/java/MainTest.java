import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without throwing and returns normally.
        Main.main(new String[0]); // No external IO or System.exit
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the deterministic results from the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();
        
        // Check filtered count
        int filteredCount = result.getFilteredCount();
        assertEquals(3, filteredCount, "filteredCount should be 3");

        // Check aggregate sum
        double aggregateSum = result.getAggregateSum();
        assertEquals(4.0, aggregateSum, "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the CSV export snapshot from the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();
        
        // Check CSV snapshot
        String csvSnapshot = result.getExportCSV();
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, csvSnapshot, "exportCSV should match expected snapshot");
    }
}