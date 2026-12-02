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
    public void testSeekClamping() {
        player.play();
        player.tick(1500);

        // Seek within bounds should set position
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek below zero should clamp to zero
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Seek above duration should clamp to duration
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Duration of track 1 is 3000ms
    }

    @Test
    public void testNavigationBounds() {
        // Initial track index should be 0
        assertEquals(0, player.getCurrentIndex());

        // Next should move to next track and reset position
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous should move to previous track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous at first track should return false
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Next at last track should return false
        player.next();
        player.next(); // Try to go beyond last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Initial volume should be 100 and not muted
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume within bounds
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below zero should clamp to zero
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above 100 should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute should set effective volume to zero
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}