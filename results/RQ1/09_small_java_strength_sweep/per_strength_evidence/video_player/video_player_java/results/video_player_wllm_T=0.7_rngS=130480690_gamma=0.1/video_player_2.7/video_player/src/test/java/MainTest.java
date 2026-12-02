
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
        // Initialize playlist with two tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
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
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Advance time by 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Advance time by another 600 ms (should reach end of track)
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to play again after reaching end
        player.play();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        // Play the player
        player.play();

        // Seek within bounds
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek past end of track
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Seek before start of track
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(1500L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Navigate to previous track
        assertTrue(player.previous());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Attempt to navigate beyond first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Attempt to navigate beyond last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}