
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
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause and check state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop and check state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the track
        player.play();

        // Advance time by 500ms and check position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Advance time beyond track duration and check position and state
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        // Play the track
        player.play();

        // Seek within bounds and check position
        player.seek(750);
        assertEquals(750L, player.getPositionMs());

        // Seek outside bounds and check position
        player.seek(1500); // Should clamp to track duration (1000ms)
        assertEquals(1000L, player.getPositionMs());

        // Move to next track and check current track and position
        player.next();
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Move to previous track and check current track and position
        player.previous();
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move out of bounds and check failure
        assertFalse(player.previous()); // Cannot go previous from first track
        assertFalse(player.next()); // Cannot go next from last track
    }

    @Test
    public void testVolumeControl() {
        // Check initial volume
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within bounds and check
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume outside bounds and check clamping
        player.setVolume(110); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}