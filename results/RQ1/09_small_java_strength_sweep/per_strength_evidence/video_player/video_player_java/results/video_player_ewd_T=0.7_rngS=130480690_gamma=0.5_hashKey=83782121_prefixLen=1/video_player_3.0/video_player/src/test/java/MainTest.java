import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("track1", "Song One", 1000));
        playlist.add(new Main.MediaTrack("track2", "Song Two", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
        assertNull(player.getCurrentTrack());
    }

    @Test
    void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should go to 1100 but clamp to 1000 (end of track)
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Reset to 0 after stop
    }

    @Test
    void testSeekClampBounds() {
        player.play();
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertEquals(500, player.seek(500));
        assertEquals(500, player.getPositionMs());

        assertEquals(1000, player.seek(1500)); // Clamp above duration
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertEquals(0, player.seek(-1)); // Clamp below zero
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testNextPreviousNavigation() {
        assertEquals(-1, player.getCurrentIndex());

        assertTrue(player.next()); // First track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next()); // Second track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // No next track
        assertEquals(-1, player.getCurrentIndex());

        assertTrue(player.previous()); // Back to second track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Back to first track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // No previous track
        assertEquals(-1, player.getCurrentIndex());

        assertTrue(player.next()); // First track again
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next()); // Second track again
        assertEquals(1, player.getCurrentIndex());

        player.stop();
        assertFalse(player.next()); // Should remain stopped and index -1
        assertEquals(-1, player.getCurrentIndex());

        assertFalse(player.previous()); // Should remain stopped and index -1
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    void testVolumeAndMuteControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Clamps above max
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps below min
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30); // Normal volume setting
        assertEquals(30, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }
}