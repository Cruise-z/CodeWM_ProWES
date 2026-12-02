import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Should be clamped to duration
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching end of track
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamped to lower bound
        player.seek(1200);
        assertEquals(1000, player.getPositionMs()); // Clamped to upper bound
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.previous()); // Should stay at the first track
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertTrue(player.next()); // Should stay at the last track
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to lower bound
        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Clamped to upper bound
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // Since Main.main does not return anything or have observable side effects, this is just a placeholder test
        // to ensure the entry point does not throw exceptions and runs deterministically.
    }
}