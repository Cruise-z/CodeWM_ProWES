import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // No external IO, System.exit, or persistent state left.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assert result.getFilteredCount() == 3 : "Expected filtered count is 3";
        assert result.getAggregateSum() == 4.0 : "Expected aggregate sum is 4.0";
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assert result.getExportCSV().equals(expectedCSV) : "Expected CSV does not match";
    }
}