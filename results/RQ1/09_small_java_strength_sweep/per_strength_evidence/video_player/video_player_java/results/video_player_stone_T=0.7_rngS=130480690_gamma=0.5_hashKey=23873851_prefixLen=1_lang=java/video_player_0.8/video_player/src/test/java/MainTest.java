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
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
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
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should change state to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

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

        // Seek below zero should clamp to zero
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek above duration should clamp to duration
        player.seek(5000);
        assertEquals(2000, player.getPositionMs()); // Duration of the first track
    }

    @Test
    public void testNavigation() {
        // Initial track index should be 0
        assertEquals(0, player.getCurrentIndex());

        // Next should move to the next track and reset position
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous should move to the previous track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous at first track should return false
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Next at last track should return false
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below zero should clamp to zero
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above 100 should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute should set effective volume to zero
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute should restore original volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}