import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that the main method runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Check the filtered count
        int filteredCount = result.getFilteredCount();
        assertEquals(3, filteredCount, "Filtered count should be 3");

        // Check the aggregate sum
        double aggregateSum = result.getAggregateSum();
        assertEquals(4.0, aggregateSum, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Check the CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        String actualCsv = result.getExportCSV();
        assertEquals(expectedCsv, actualCsv, "Export CSV should match expected snapshot");
    }
}