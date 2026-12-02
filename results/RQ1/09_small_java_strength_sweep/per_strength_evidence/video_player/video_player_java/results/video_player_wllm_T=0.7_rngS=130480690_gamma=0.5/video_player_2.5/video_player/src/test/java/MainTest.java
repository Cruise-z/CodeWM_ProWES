import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
        assertEquals(Main.State.STOPPED, player.getState()); // Stopped at end-of-track
    }

    @Test
    public void testSeekBounds() {
        player.play();

        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(-100);
        assertEquals(0L, player.getPositionMs()); // Clamped to lower bound

        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to upper bound (track duration)
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.next()); // No next track initially
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // No next track again
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // No previous track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}