import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and add tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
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
    public void testTickProgression() {
        // Start playing
        player.play();

        // Tick 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick another 600ms, reaching end of track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        // Seek to position within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond end of track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek before start of track
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Try moving to next track again (should fail)
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Try moving to previous track again (should fail)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 100
        assertEquals(100, player.getVolume());

        // Set volume to 50
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());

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