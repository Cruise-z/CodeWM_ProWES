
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
        
        // Tick the player forward
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick the player forward beyond track duration
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        // Play the player
        player.play();

        // Seek within track duration
        long seekPosition = player.seek(1000);
        assertEquals(1000, seekPosition);

        // Seek beyond track duration (should clamp to track duration)
        seekPosition = player.seek(2000);
        assertEquals(1500, seekPosition); // duration of first track

        // Seek to negative position (should clamp to 0)
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition);

        // Move to next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move to next track when already at the end
        assertFalse(player.next());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Attempt to move to previous track when already at the beginning
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Verify initial volume and mute state
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to a valid level
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());

        // Set volume to an out-of-bounds level and verify clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}