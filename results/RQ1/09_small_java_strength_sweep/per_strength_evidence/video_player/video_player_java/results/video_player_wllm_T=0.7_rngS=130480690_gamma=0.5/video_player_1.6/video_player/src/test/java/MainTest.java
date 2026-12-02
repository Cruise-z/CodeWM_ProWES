import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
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
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0L, player.seek(-100L));
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.seek(1500L));
        assertEquals(1000L, player.getPositionMs());
        assertEquals(500L, player.seek(500L));
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // Already at last track
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Already at first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main runs without exceptions and does not leave the player in an invalid state.
        Main.main(new String[]{});
        // Since Main.main does not expose any state, we can't check internal state directly.
        // However, we can assert that no exceptions are thrown during its execution.
    }
}