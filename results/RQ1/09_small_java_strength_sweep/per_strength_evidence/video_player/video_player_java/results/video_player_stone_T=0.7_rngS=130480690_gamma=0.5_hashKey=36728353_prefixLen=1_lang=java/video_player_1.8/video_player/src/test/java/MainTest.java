import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        player.tick(2000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1500);
        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // Clamped to duration
        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Clamped to 0
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertFalse(player.next()); // Already at the last track
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertTrue(player.previous());
        assertFalse(player.previous()); // Already at the first track
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        player.stop();
        assertEquals(0, player.getPositionMs()); // Position reset on navigation
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Clamped to 100
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to 0
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // Assuming Main.main runs deterministically without side effects
    }
}