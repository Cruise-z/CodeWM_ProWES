import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo 2", 2000L);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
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
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(200L);
        assertEquals(200L, player.getPositionMs());
        player.tick(800L);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stop at end of track
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(200L);
        assertEquals(200L, player.getPositionMs());
        player.seek(-100L); // Clamps to 0
        assertEquals(0L, player.getPositionMs());
        player.tick(2000L); // Advance to end of track
        assertEquals(1000L, player.getPositionMs());
        player.seek(2000L); // Clamps to duration
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stop after seek
    }

    @Test
    public void testNextPrevious() {
        assertFalse(player.next()); // No next at start
        assertTrue(player.next()); // Move to track 2
        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.previous()); // No previous at start
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume()); // Default volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120); // Volume clamping
        assertEquals(100, player.getVolume());
        player.setVolume(-20);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(0);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testPlaylistNavigationAndReset() {
        player.play();
        player.tick(200L); // Advance position
        assertTrue(player.next()); // Move to track 2
        assertEquals(2000L, player.getDurationMs());
        assertTrue(player.previous()); // Move back to track 1
        assertEquals(1000L, player.getDurationMs());
        assertEquals(200L, player.getPositionMs()); // Position preserved
    }
}