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
        assertEquals(Main.State.STOPPED, player.getState()); // Reached end of track
    }

    @Test
    public void testSeekBounds() {
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Duration of first track is 3000
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertFalse(player.next()); // No next track
        assertTrue(player.previous());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        assertFalse(player.previous()); // No previous track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Volume clamped to 100
    }
}