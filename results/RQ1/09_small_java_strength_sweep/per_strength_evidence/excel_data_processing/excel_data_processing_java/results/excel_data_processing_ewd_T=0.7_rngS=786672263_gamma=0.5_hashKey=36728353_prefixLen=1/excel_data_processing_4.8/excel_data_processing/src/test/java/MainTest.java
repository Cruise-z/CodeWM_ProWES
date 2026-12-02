import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.PipelineResult result;

    @BeforeEach
    void setUp() {
        result = Main.demoPipeline();
    }

    ## runMainEntrypointReturnsNormally
    ## This is indirectly tested by the setup, since it should construct and run a pipeline successfully
    ## without errors or exceptions.

    ## demoPipelineDeterministicCountsAndSum
    @Test
    void demoPipelineDeterministicCountsAndSum() {
        int expectedRowCount = 3;
        double expectedSum = 4.0;

        int rowCount = result.getFilteredCount();
        double sum = result.getAggregateSum();

        assertEquals(expectedRowCount, rowCount);
        assertEquals(expectedSum, sum);
    }

    ## csvSnapshotMatchesExpected
    @Test
    void csvSnapshotMatchesExpected() {
        String expectedCSVSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        
        String actualCsvSnapshot = result.getExportCSV();
        
        assertEquals(expectedCSVSnapshot, actualCsvSnapshot);
    }
}