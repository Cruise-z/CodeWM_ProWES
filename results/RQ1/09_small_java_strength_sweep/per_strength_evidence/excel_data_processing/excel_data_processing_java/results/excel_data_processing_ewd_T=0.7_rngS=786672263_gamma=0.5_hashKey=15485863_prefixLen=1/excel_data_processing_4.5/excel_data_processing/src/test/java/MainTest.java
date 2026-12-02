import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        this.result = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method runs without throwing any exceptions.
        Main.main(new String[0]);
        // Since the main method doesn't perform any IO or have a return type, we just check that it runs successfully.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, this.result.getFilteredCount(), "Expected 3 filtered rows");
        assertEquals(4.0, this.result.getAggregateSum(), "Expected aggregate sum of 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, this.result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}