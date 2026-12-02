import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    void setUp() {
        // Initialize the playlist with some tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        player = new Main.Player(playlist);

        // Initialize the deterministic clock
        clock = new Main.DeterministicClock();
    }

    @Test
    void testPlayerStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance the clock by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance the clock beyond the track duration to trigger the end-of-track stop
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Position should be clamped to track duration

        // Pause should have no effect in STOPPED state
        player.pause();
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek within the track bounds
        player.seek(200);
        assertEquals(200, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek outside the track bounds
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek back to 0 and play the next track
        player.seek(0);
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Play the next track and pause it
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(250);
        assertEquals(250, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Resume playing after pausing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Seek within the track bounds
        player.seek(200);
        assertEquals(200, player.getPositionMs());

        // Seek outside the track bounds
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Navigate to the next track
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Navigate back to the previous track
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Navigate back when already at the first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Navigate forward when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
    }

    @Test
    void testVolumeControl() {
        // Check initial volume settings
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above max (should clamp to 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume to 50 while muted
        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute again to check effective volume is 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testMainEntryPoint() {
        // Call the main entry point
        Main.main(new String[]{});

        // This test checks that Main.main runs without exceptions
        // Additional assertions can be added here if needed to verify the state after main() has executed
    }
}