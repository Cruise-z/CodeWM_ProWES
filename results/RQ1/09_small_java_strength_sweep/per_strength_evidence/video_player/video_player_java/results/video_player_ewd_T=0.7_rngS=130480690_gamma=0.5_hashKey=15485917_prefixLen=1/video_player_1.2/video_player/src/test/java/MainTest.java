import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // Since Main.main only sets up a demo and returns, we don't need to assert anything here.
    }

    @Test
    public void testPlayerPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600); // Should hit end of track
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(1500);
        assertEquals(1000L, player.getPositionMs()); // End of first track

        player.next();
        player.seek(1500);
        assertEquals(1500L, player.getPositionMs()); // Within second track
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // Can't go previous from first track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Still can't go previous from first track

        assertTrue(player.next());
        assertFalse(player.next()); // Can't go next past last track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}