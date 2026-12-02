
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
        // Initialize a sample playlist
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Initialize a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the playlist
        player.play();

        // Simulate time passing with ticks
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance past the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testSeekNavigationBounds() {
        // Play the playlist
        player.play();

        // Seek within bounds
        long seekPosition = player.seek(600);
        assertEquals(600, seekPosition);

        // Seek beyond bounds should clamp to track duration
        seekPosition = player.seek(1500);
        assertEquals(1000, seekPosition); // Clamped to track duration

        // Seek negative should clamp to 0
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition); // Clamped to start of track

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(1500, player.getDurationMs());

        // Navigate to previous track
        assertTrue(player.previous());
        assertEquals(1000, player.getDurationMs());

        // Navigate out of bounds should stop playback
        assertFalse(player.previous()); // No previous track, stops
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to next track out of bounds should stop playback
        player.next(); // Move to track 1
        player.next(); // No next track, stops
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above bounds should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume below bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}