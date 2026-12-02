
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
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check progression
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Pause and check progression stop
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        // Stop and check reset
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekClampingAndNavigationBounds() {
        // Seek within track bounds
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Seek beyond track duration (should clamp to track end)
        player.seek(6000);
        assertEquals(5000, player.getPositionMs());

        // Navigate to next track and check progression start from beginning
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(4000, player.getDurationMs());

        // Navigate to previous track and check progression start from beginning
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(5000, player.getDurationMs());

        // Attempt to navigate beyond next bounds and check failure
        player.setcurrentIndex(1);
        assertFalse(player.next());

        // Attempt to navigate beyond previous bounds and check failure
        player.setcurrentIndex(0);
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        // Set default volume and check it's set correctly
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute player and check effective volume becomes 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and check effective volume becomes the previously set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Verify effective volume is clamped to [0..100] while muted
        player.setVolume(110);
        assertEquals(110, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainDemo() {
        // Execute the main method in a controlled manner
        Main.main(null);

        // Verify the internal setup of player based on initial actions
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(6000, player.getPositionMs()); // 6000ms = track1 + track2
    }
}