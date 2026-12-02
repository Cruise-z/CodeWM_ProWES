import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    private Main.Player player;

    @BeforeEach
    public void setUp() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        playlist.add(new Main.MediaTrack("t2", "Another Demo", 2000));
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
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(300);
        assertEquals(300L, player.getPositionMs());
        player.tick(800);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(300);
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.next()); // No next track
        assertTrue(player.previous()); // Move back to track 1
        assertFalse(player.previous()); // No previous track
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        assertEquals(75, player.getVolume());

        player.setVolume(120);
        assertEquals(100, player.getEffectiveVolume());
        assertEquals(100, player.getVolume());

        player.setVolume(-20);
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}