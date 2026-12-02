import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position does not change in PAUSED state

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(1000);

        assertEquals(1000, player.getPositionMs());

        player.seek(-100); // Seek below 0
        assertEquals(0, player.getPositionMs());

        player.seek(5000); // Seek beyond duration
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();

        assertTrue(player.next()); // Move to track 2
        assertEquals(1, player.getCurrentIndex());
        assertEquals(4000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // State changes to STOPPED after navigation

        assertFalse(player.next()); // Already at last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Move to track 1
        assertEquals(0, player.getCurrentIndex());
        assertEquals(3000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // State changes to STOPPED after navigation

        assertFalse(player.previous()); // Already at first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Volume above max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume below min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}