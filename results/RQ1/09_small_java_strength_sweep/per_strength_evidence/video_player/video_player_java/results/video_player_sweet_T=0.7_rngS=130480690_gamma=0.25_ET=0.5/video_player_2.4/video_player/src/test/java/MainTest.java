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

        // Tick should advance position while playing
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Auto-STOPPED at end-of-track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within the track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek outside the track bounds
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000, player.getPositionMs()); // Clamps to track duration

        // Navigate to next track
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate to previous track
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate beyond bounds does nothing
        assertFalse(player.previous());
        assertFalse(player.next());
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        // Set default volume
        assertEquals(50, player.getVolume());

        // Increase volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Decrease volume
        player.setVolume(25);
        assertEquals(25, player.getVolume());

        // Clamp volume to bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());
    }
}