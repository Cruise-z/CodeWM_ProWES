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

        // Tick should progress the position
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause should change state to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not change position in PAUSED state
        player.tick(1000);
        assertEquals(1500, player.getPositionMs());

        // Stop should change state to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        player.play();
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek to a valid position within the track
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        // Seek to a position before the track start
        player.seek(-500);
        assertEquals(0, player.getPositionMs());

        // Seek to a position after the track end
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Duration of the first track
    }

    @Test
    public void testNextPrevious() {
        // Initial track should be the first one
        assertEquals("t1", player.getCurrentTrack().getId());

        // Move to the next track
        assertTrue(player.next());
        assertEquals("t2", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals("t1", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Attempt to go previous from the first track should fail
        assertFalse(player.previous());
        assertEquals("t1", player.getCurrentTrack().getId());

        // Attempt to go next from the last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals("t2", player.getCurrentTrack().getId());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to a valid level
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below the minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above the maximum
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}