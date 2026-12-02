import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000L));
        playlist.add(new Main.MediaTrack("t2", "Another Demo", 500L));
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseAndStop() {
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(200L);
        assertEquals(200L, player.getPositionMs());
        assertEquals(800L, player.getDurationMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(300L); // Time should not change in PAUSED state
        assertEquals(200L, player.getPositionMs());
        assertEquals(800L, player.getDurationMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(800L, player.getDurationMs());
        assertTrue(player.next()); // Move to next track
    }

    @Test
    void testSeekWithinBounds() {
        player.play();
        long positionAfterSeek = player.seek(300L);
        assertEquals(300L, positionAfterSeek);
    }

    @Test
    void testSeekOutsideBounds() {
        long positionAfterSeekLow = player.seek(-100L);
        assertEquals(0L, positionAfterSeekLow);
        
        player.tick(200L); // Move forward in time
        long positionAfterSeekHigh = player.seek(2000L);
        long expectedPosition = 800L; // Duration of the current track
        assertEquals(expectedPosition, positionAfterSeekHigh);
    }

    @Test
    void testNextPreviousNavigation() {
        assertTrue(player.next()); // Move to t2
        assertFalse(player.next()); // No next track
        assertTrue(player.previous()); // Move to t1
        assertFalse(player.previous()); // No previous track
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-20);
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}