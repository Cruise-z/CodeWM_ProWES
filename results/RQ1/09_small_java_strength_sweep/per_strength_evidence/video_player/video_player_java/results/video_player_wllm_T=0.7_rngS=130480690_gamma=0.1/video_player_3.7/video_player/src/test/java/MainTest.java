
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
        // Initialize a sample playlist with media tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        // Verify initial state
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
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance time by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance time by another 1100ms (should reach end of track)
        player.tick(1100);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, player.getPositionMs()); // Duration of first track
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within the first track
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        // Seek outside the first track's duration (should clamp to track duration)
        player.seek(2000);
        assertEquals(1500, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 2", player.getCurrentTrack().getTitle());

        // Try to move to the next track again (should fail)
        assertFalse(player.next());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());

        // Try to move to the previous track again (should fail)
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to a valid level and check it
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to an out-of-bounds level and check it clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute the player and check effective volume becomes 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player and check effective volume returns to actual volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}