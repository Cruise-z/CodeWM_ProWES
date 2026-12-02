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
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at the end of the track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(300);
        assertEquals(300L, player.getPositionMs());
        player.seek(-100L); // Underflow should clamp to 0
        assertEquals(0L, player.getPositionMs());
        player.tick(2000L); // Move to end of track
        player.seek(2500L); // Overflow should clamp to duration
        assertEquals(2000L, player.getPositionMs());
        player.tick(100L); // No progress beyond duration
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at the end of the track
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.next()); // No next track, stay at the last track and return false
        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.previous()); // No previous track, stay at the first track and return false
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Volume clamped to max of 100
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-20);
        assertEquals(0, player.getVolume()); // Volume clamped to min of 0
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Volume remains at 0 but effective volume resets to current volume
    }
}