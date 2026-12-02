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

        // Tick should not change position while paused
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
        player.tick(1500);

        // Seek to a valid position
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek to a position less than 0 should clamp to 0
        player.seek(-500);
        assertEquals(0, player.getPositionMs());

        // Seek to a position greater than duration should clamp to duration
        player.seek(5000);
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testNextPrevious() {
        // Initial track should be the first one
        assertEquals("t1", player.getCurrentTrack().getId());

        // Next should move to the second track and reset position
        assertTrue(player.next());
        assertEquals("t2", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Previous should move back to the first track and reset position
        assertTrue(player.previous());
        assertEquals("t1", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Previous on the first track should fail
        assertFalse(player.previous());

        // Next on the last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 100
        assertEquals(100, player.getVolume());

        // Set volume to a valid level
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Set volume below 0 should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above 100 should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
    }
}