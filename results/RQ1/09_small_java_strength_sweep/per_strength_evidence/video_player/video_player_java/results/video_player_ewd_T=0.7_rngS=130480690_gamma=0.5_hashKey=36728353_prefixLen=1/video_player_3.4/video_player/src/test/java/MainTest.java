import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);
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
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(500L); // Reach the end of the current track
        assertEquals(1000L, player.getPositionMs());
        assertTrue(player.isStoppedOrPaused());
        assertEquals(1000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(100L); // No effect after reaching the end of the track
        assertEquals(1000L, player.getPositionMs());
        assertTrue(player.isStoppedOrPaused());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(200L); // Current position is 200ms

        long seekToStart = player.seek(-100L); // Seek to before 0
        assertEquals(0L, seekToStart);
        assertEquals(200L, player.getPositionMs()); // Position remains unchanged

        long seekToEnd = player.seek(2000L); // Seek beyond track duration
        assertEquals(1000L, seekToEnd); // Clamped to track duration
        assertTrue(player.isStoppedOrPaused()); // Auto-stop after seek

        long seekInTrack = player.seek(300L); // Valid seek
        assertEquals(300L, seekInTrack);
        assertFalse(player.isStoppedOrPaused());
        assertEquals(300L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.isStoppedOrPaused());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        assertFalse(player.next()); // No next track
        assertTrue(player.isStoppedOrPaused());
        assertEquals(2000L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.isStoppedOrPaused());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        assertFalse(player.previous()); // No previous track
        assertTrue(player.isStoppedOrPaused());
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.setVolume(200); // Volume above max
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-20); // Volume below min
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    private boolean isPlayerStoppedOrPaused(Main.Player player) {
        return player.getState() == Main.State.STOPPED || player.getState() == Main.State.PAUSED;
    }
}