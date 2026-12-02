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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        player.seek(2000); // Out of bounds, clamp to duration
        assertEquals(1000L, player.getPositionMs());
        player.seek(-100); // Out of bounds, clamp to 0
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next(); // Move to track 2
        assertEquals(1, player.getCurrentIndex());
        player.next(); // No next track, stay at track 2
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        player.previous(); // Move back to track 1
        assertEquals(0, player.getCurrentIndex());
        player.previous(); // No previous track, stay at track 1
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(110); // Out of bounds, clamp to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Out of bounds, clamp to 0
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}