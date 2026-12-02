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
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track 1
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs()); // Position reset after stop
        assertEquals(1, player.getCurrentIndex()); // Moved to next track

        player.play();
        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0L, player.seek(-100));
        assertEquals(0L, player.getPositionMs());

        assertEquals(1000L, player.seek(1000));
        assertEquals(1000L, player.getPositionMs());

        assertEquals(500L, player.seek(500));
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertFalse(player.next()); // Already at last track
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertTrue(player.previous()); // Move to first track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Already at first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}