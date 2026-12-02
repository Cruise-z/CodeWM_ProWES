import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        playlist.add(new Main.MediaTrack("t3", "Demo Track 3", 5000));

        // Initialize the player with the sample playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainDemo() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testPlaybackStateMachine() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the clock to advance position
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance position beyond track duration to trigger end-of-track behavior
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs()); // Position should remain at the track's end
    }

    @Test
    void testSeekAndNavigation() {
        // Seek within the track duration
        player.play();
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Seek outside the track duration (exceed)
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());

        // Seek outside the track duration (below zero)
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate past the boundaries
        assertFalse(player.previous()); // No previous track available
        assertFalse(player.next());      // No next track available
    }

    @Test
    void testVolumeControl() {
        // Check initial volume
        assertEquals(50, player.getVolume());

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above max (clamp to 100)
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Set volume below min (clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Check effective volume when muted
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Check effective volume when unmuted
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}