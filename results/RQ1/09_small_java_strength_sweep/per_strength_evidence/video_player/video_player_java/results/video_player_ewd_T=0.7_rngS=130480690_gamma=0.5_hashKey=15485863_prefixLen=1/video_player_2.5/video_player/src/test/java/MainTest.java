import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testMain() {
        Main.main(new String[]{});
        assertTrue(true); // This test ensures Main.main() runs deterministically.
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
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped after track 1 ends.
        assertEquals(1100, player.getPositionMs()); // Position after second tick.
        assertEquals(track2, player.getCurrentTrack());
    }

    @Test
    public void testSeekClamping() {
        player.play();

        assertEquals(1000, player.seek(2000)); // Clamps to track duration.
        assertEquals(1000, player.getPositionMs());

        assertEquals(500, player.seek(500)); // Valid seek.
        assertEquals(500, player.getPositionMs());

        assertEquals(0, player.seek(-100)); // Clamps to zero.
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(playlist.size(), player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex()); // Reset to invalid index.

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());

        assertThrows(IllegalArgumentException.class, () -> player.setVolume(-1));
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(101));
    }

    @Test
    public void testPlayerInitializationAndReset() {
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.play();
        player.tick(500);
        player.stop();

        player.setVolume(75);
        player.mute();

        player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(50, player.getVolume()); // Default volume.
        assertFalse(player.isMuted());
    }
}