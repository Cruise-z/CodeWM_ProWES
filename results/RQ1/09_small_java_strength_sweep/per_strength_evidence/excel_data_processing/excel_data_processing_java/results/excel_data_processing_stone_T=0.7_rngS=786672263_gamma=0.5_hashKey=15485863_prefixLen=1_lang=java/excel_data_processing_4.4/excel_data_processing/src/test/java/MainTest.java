import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        result = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Assertions.assertEquals(3, result.getFilteredCount());
        Assertions.assertEquals(4.0, result.getAggregateSum(), 0.01);
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        Assertions.assertEquals(expectedCsv, result.getExportCSV());
    }
}