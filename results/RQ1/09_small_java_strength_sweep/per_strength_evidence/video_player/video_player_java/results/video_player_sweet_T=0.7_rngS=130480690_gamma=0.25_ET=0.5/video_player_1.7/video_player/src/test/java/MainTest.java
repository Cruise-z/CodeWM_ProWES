import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions and does not have side effects.
    }

    @Test
    public void testPlaybackStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from STOPPED to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick clamps at duration
        player.tick(600);
        assertEquals(1000, player.getPositionMs());

        // Auto-STOPPED at end-of-track
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reset after STOPPED
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within track duration
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek clamps to track duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek clamps to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot move previous from first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Cannot move next from last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume clamps to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}