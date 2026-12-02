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

        // Advance position beyond track duration to trigger stop
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Seek within the valid range
        player.play();
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek outside the valid range (greater than duration)
        player.seek(5000);
        assertEquals(3000, player.getPositionMs());

        // Seek outside the valid range (negative position)
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Navigate past the start of the playlist
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Navigate past the end of the playlist
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Check default volume settings
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max (should clamp to 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set to a reasonable volume in-between
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute player (effective volume should drop to 0)
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player (effective volume should go back to last volume value)
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}