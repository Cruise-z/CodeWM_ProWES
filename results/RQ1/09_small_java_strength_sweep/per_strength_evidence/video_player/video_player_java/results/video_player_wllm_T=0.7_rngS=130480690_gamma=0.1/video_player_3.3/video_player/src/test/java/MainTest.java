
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

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms, which should reach the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Ensures it stopped at the end
    }

    @Test
    public void testSeekBounds() {
        // Play the player
        player.play();

        // Seek within the track bounds
        player.seek(750);
        assertEquals(750, player.getPositionMs());

        // Seek beyond the track duration (should clamp to max)
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek before the track start (should clamp to min)
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        // Verify initial current index
        assertEquals(0, player.getCurrentIndex());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Cannot move to next track when already at the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Cannot move to previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Verify default volume
        assertEquals(50, player.getVolume());

        // Increase volume to 90
        player.setVolume(90);
        assertEquals(90, player.getVolume());

        // Cannot set volume above 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Cannot set volume below 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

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