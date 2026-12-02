
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize the playlist with some tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize the player with the playlist
        player = new Main.Player(playlist);

        // Initialize the deterministic clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayerStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player to simulate time passing
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance the clock by 600 ms, which should go beyond the track duration
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Position should be clamped to track duration
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within the valid range
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond the valid range
        player.seek(2000);
        assertEquals(1000, player.getPositionMs()); // Position should be clamped to track duration

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after navigation
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());

        // Navigate back to the previous track
        assertFalse(player.previous()); // No track before the first one
        assertEquals(0, player.getCurrentIndex());

        // Navigate to the next track again
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after navigation
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume within the valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume beyond the valid range
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // Call the main entry point method
        Main.main(new String[]{});

        // No assertions needed here, just ensuring it runs without exceptions
    }
}