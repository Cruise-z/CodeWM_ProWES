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
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // Since Main.main does not have any assertions or outputs to verify,
        // we assume it runs without exceptions and returns cleanly.
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Clamped to track duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(1500); // Out of bounds, clamped to 1000 ms (track duration)
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // Reached the end of the playlist
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // At the start of the playlist
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(150); // Out of bounds, clamped to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Out of bounds, clamped to 0
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}