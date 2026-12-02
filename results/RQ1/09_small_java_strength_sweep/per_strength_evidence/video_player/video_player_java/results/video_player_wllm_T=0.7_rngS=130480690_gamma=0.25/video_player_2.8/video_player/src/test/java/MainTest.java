
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        // Initialize track objects
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Create a sample playlist
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayerStateMachine() {
        // Initial state check
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Advance time
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Advance time beyond track duration to check auto-stop
        player.tick(600);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        // Seek within bounds
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        
        // Seek beyond upper bound
        player.seek(2000);
        assertEquals(player.getCurrentTrack().getDurationMs(), player.getPositionMs());
        
        // Seek below lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        
        // Navigate to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        // Navigate back to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        // Navigate past boundary
        assertFalse(player.previous()); // Cannot go previous from first track
        
        // Navigate past boundary
        player.next();
        assertFalse(player.next()); // Cannot go next past last track
    }

    @Test
    public void testVolumeControl() {
        // Check initial volume
        assertEquals(50, player.getVolume());
        
        // Increase volume above max
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        // Decrease volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume is still zero because of previous setVolume(-10)
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        
        // Check effective volume when muted
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test ensures that Main.main runs without side effects and returns cleanly
        Main.main(null); // No assertions needed, just verify no exceptions occur
    }
}