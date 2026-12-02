import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Song One", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Song Two", 1500);

        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600); // Should advance to 1100ms and move to the next track
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(100L, player.getPositionMs()); // Position in the next track

        player.stop();
        assertEquals(0L, player.getPositionMs());
        assertEquals(1L, player.getCurrentIndex());

        player.next(); // Should stay on last track and stop
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(500); // Initially stopped, should not seek
        assertEquals(0L, player.getPositionMs());

        player.play();
        player.seek(1200); // Valid seek within bounds
        assertEquals(1200L, player.getPositionMs());

        player.seek(2000); // Clamped to duration
        assertEquals(1000L, player.getPositionMs());

        player.seek(-100); // Clamped to 0
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.next()); // Move to next track
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next()); // No next track, should stop
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous()); // Move back to previous track
        assertEquals(0L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous()); // No previous track, should stop
        assertEquals(0L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Clamped to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamped to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getVolume()); // Still 0 but now unmuted
        assertEquals(0, player.getEffectiveVolume());
    }
}