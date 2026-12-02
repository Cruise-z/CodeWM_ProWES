
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially, player should be stopped
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        // Start playing the player
        player.play();

        // Advance time by 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Advance time beyond the track duration to trigger auto-stop
        player.tick(600); // 500 + 600 = 1100 ms, which is beyond 1000 ms
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within bounds
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        // Seek beyond upper bound
        player.seek(2000L);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration

        // Seek below lower bound
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs()); // Clamped to 0

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after navigation
        assertEquals(1500L, player.getDurationMs()); // Duration of second track
        assertEquals(1, player.getCurrentIndex());

        // Navigate to previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after navigation
        assertEquals(1000L, player.getDurationMs()); // Duration of first track
        assertEquals(0, player.getCurrentIndex());

        // Attempt to navigate beyond next track bounds
        assertFalse(player.next());

        // Attempt to navigate beyond previous track bounds
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above upper bound
        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to 100

        // Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to 0

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Should be original volume
    }
}