import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and add tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerLifecycle() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek the player
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t2", player.getCurrentTrack().getTitle());

        // Previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t1", player.getCurrentTrack().getTitle());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        // Seek before the start of the track
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Seek within the track duration
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek after the end of the track
        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // Duration of the first track
    }

    @Test
    public void testNavigationBounds() {
        // Navigate to the next track
        assertTrue(player.next());
        assertEquals("t2", player.getCurrentTrack().getTitle());

        // Try navigating to the next track again (should fail)
        assertFalse(player.next());
        assertEquals("t2", player.getCurrentTrack().getTitle());

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals("t1", player.getCurrentTrack().getTitle());

        // Try navigating to the previous track again (should fail)
        assertFalse(player.previous());
        assertEquals("t1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to a valid level
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below the minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above the maximum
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