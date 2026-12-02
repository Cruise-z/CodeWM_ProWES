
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

        // Create a player with the sample playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        // Initial state check after construction
        assertEquals(Main.State.PAUSED, player.getState());

        // Play transition
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause transition
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop transition
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        // Start playing
        player.play();

        // Progress 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Progress 1500ms -> reach end of first track, should auto stop
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, player.getPositionMs());
    }

    @Test
    public void testSeekClampingAndNavigationBounds() {
        // Seek within bounds
        player.seek(600);
        assertEquals(600, player.getPositionMs());

        // Seek beyond upper bound of first track, clamps to track duration (1500ms)
        player.seek(2000);
        assertEquals(1500, player.getPositionMs());

        // Seek beyond lower bound, clamps to 0ms
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Navigate to next track, which should auto-pause and reset position to 0
        assertTrue(player.next());
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 2", player.getCurrentTrack().getTitle());

        // Navigate to previous track, which should auto-pause and reset position to 0
        assertTrue(player.previous());
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());

        // Cannot navigate backward if on first track, hence returns false
        assertFalse(player.previous());

        // Cannot navigate forward beyond last track, hence returns false
        player.next();
        player.next();
        assertFalse(player.next());

        // Cannot seek on empty playlist
        player.stop();
        player.playlist.tracks.clear(); // Clear all tracks
        player.seek(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        // Default volume 50 before changing
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume 60 clamped to 60
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());

        // Increase above bounds and clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease below bounds and clamp to 0
        player.setVolume(-15);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute player
        player.setVolume(60);
        player.mute();
        assertEquals(60, player.getVolume());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume becomes 0 while muted
        assertTrue(player.isMuted());

        // Unmute player
        player.unmute();
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume()); // Effective volume becomes original volume post-mute
        assertFalse(player.isMuted());
    }
}