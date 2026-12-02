import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and player before each test
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Test play, pause, and stop methods
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        // Test tick method for progression and stopping at end of track
        player.play();
        assertEquals(0L, player.getPositionMs());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(1600); // Should stop at 2000ms
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekNavigation() {
        // Test seek method for clamping and navigation methods for bounds
        player.play();
        assertEquals(0L, player.getPositionMs());
        player.seek(1500);
        assertEquals(1500L, player.getPositionMs());
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(3500);
        assertEquals(2000L, player.getPositionMs()); // Clamped to end of current track

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(3000L, player.getDurationMs());

        assertFalse(player.next()); // No next track
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());

        assertFalse(player.previous()); // No previous track
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Test volume control including mute and unmute
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}