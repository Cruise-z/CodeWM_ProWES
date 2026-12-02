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
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from STOPPED state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 2000ms
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 6000ms -> Should stop at the end of the track
        player.tick(6000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Current track should remain the same after auto stop
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Play from STOPPED state (after end of track)
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Current track should have restarted from beginning
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Seek within the boundaries
        player.play();
        player.tick(2000);
        long seekPosition = player.seek(2500);
        assertEquals(2500, seekPosition);
        assertEquals(2500, player.getPositionMs());

        // Seek outside the boundaries: clamps to 0 and getDurationMs()
        long seekBeforeStart = player.seek(-1000);
        assertEquals(0, seekBeforeStart);
        assertEquals(0, player.getPositionMs());

        long seekAfterEnd = player.seek(6000);
        assertEquals(3000, seekAfterEnd);
        assertEquals(3000, player.getPositionMs());

        // Navigate to next track
        boolean nextSuccessful = player.next();
        assertTrue(nextSuccessful);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Navigate to previous track
        boolean previousSuccessful = player.previous();
        assertTrue(previousSuccessful);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Navigate past start
        for (int i = 0; i <= 4; i++) {
            player.previous();
        }
        assertFalse(player.previous()); // No track available to go previous
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Navigate past end
        for (int i = 0; i <= 4; i++) {
            player.next();
        }
        assertFalse(player.next()); // No track available to go next
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 3", player.getCurrentTrack().getTitle());
    }

    @Test
    void testVolumeControl() {
        // Check initial volume is default value (50)
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max (100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min (0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Check volume is properly muted
        player.setVolume(75);
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Check volume is properly unmuted
        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Check volume is properly muted after setting again
        player.setVolume(20);
        player.mute();
        assertEquals(20, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}