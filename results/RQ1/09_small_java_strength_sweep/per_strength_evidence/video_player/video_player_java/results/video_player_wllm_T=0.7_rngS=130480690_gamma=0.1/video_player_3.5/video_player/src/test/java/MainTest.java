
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
    public void testPlayPauseStopStateMachine() {
        // Initially, the player should be stopped
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Resume playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        // Start playing
        player.play();

        // Advance time by 500 ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance time by another 600 ms, which should go past the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Position clamped to track duration

        // Verify we're still on the first track
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        // Start playing
        player.play();

        // Seek within the track
        player.seek(750);
        assertEquals(750, player.getPositionMs());

        // Seek outside the bounds of the track, clamped to track duration
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Seek outside the bounds of the track, clamped to track start
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Verify the position resets
        assertEquals(0, player.getPositionMs());

        // Move to the next track again, which should fail since we're at the last track
        assertFalse(player.next());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Verify the position resets
        assertEquals(0, player.getPositionMs());

        // Move to the previous track again, which should fail since we're at the first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to an out-of-bounds value (greater than 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume to an out-of-bounds value (less than 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}