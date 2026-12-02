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

        // Tick should progress positionMs
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should change state to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500, player.getPositionMs()); // Position should remain unchanged

        // Play should resume from paused state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Stop should change state to STOPPED and reset positionMs
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndBounds() {
        // Seek within track bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek beyond track duration should clamp to duration
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Seek negative time should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        // Initial track index should be 0
        assertEquals(0, player.getCurrentIndex());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset on track change
        assertEquals(Main.State.STOPPED, player.getState()); // State should be STOPPED after track change

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move previous from first track should fail
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to move next from last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Initial volume should be 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute should restore effective volume to original volume
        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Set volume outside bounds should clamp
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-50);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}