import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        playlist.add(new Main.MediaTrack("t2", "Another Demo", 2000));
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
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(200);
        assertEquals(200L, player.getPositionMs());
        player.tick(800);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        player.tick(100);
        assertEquals(1000L, player.getPositionMs()); // Stays at durationMs
    }

    @Test
    void testSeekBounds() {
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(1500);
        assertEquals(1000L, player.getPositionMs()); // Clamps to current track's durationMs
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // Already at last track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Already at first track
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Clamps to max
        player.setVolume(-20);
        assertEquals(0, player.getVolume()); // Clamps to min
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}