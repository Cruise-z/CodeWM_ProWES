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
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop should transition to STOPPED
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
        // Start playing
        player.play();

        // Seek to 500ms
        assertEquals(500, player.seek(500));

        // Seek beyond end of track should clamp to duration
        assertEquals(1000, player.seek(2000));

        // Seek before start of track should clamp to 0
        assertEquals(0, player.seek(-100));
    }

    @Test
    public void testNavigationBounds() {
        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Moving next again should fail since we're at the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Moving previous again should fail since we're at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to 50
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Volume should be clamped between 0 and 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute should set effective volume to 0
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}