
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
        // Verify initial state
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and verify state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause and verify state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop and verify state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the track
        player.play();

        // Advance time by 500ms and verify position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Advance time beyond track duration and verify auto stop
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs()); // Duration of first track
    }

    @Test
    public void testSeekAndNavigation() {
        // Play the track
        player.play();

        // Seek within the track and verify position
        player.seek(750);
        assertEquals(750L, player.getPositionMs());

        // Seek outside the track bounds and verify clamping
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Duration of first track

        // Move to the next track and verify current track
        assertTrue(player.next());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Move to the previous track and verify current track
        assertTrue(player.previous());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move to the previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move to the next track when already at the last track
        player.seek(1500); // End of second track
        player.tick(1); // Trigger stop
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        // Verify initial volume settings
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within valid range and verify
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below minimum and verify clamping
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above maximum and verify clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute player and verify effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and verify effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}