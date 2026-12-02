import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // No assertion needed as we just want to ensure it runs without errors
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assert result.getFilteredCount() == 3 : "Filtered count should be 3";
        assert result.getAggregateSum() == 4.0 : "Aggregate sum should be 4.0";
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\n" +
                            "US,Widget,3\n" +
                            "US,Widget,foo";
        assert result.getExportCSV().equals(expectedCsv) : "Exported CSV does not match expected";
    }
}