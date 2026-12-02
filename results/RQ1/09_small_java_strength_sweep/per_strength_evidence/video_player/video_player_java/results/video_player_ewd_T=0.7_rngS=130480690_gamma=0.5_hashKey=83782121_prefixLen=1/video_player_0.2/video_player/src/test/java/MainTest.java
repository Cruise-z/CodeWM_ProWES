import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and player before each test
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should change state to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress position
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        // Pause should change state to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not progress position while paused
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        // Stop should change state to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        // Seek to a valid position
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek to a position before the start
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Seek to a position after the end of the track
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Duration of the first track is 3000 ms
    }

    @Test
    public void testNextPrevious() {
        // Initially on the first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Try to go previous when already on the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Try to go next when already on the last track
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 100
        assertEquals(100, player.getVolume());

        // Set volume to a valid level
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Set volume below the minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above the maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute should restore the original volume
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}