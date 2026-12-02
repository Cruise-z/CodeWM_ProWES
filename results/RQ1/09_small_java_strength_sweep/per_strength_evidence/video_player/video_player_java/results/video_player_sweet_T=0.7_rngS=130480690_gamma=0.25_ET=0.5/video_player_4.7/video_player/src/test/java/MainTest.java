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

        // Advance another 6000ms, which is past the track duration (3000ms)
        player.tick(6000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position should have clamped to track duration (3000ms) after auto stop
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Seek within the valid range
        player.play();
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Seek outside the valid range (greater than duration)
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamps to track duration

        // Seek outside the valid range (negative time)
        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Clamps to 0

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past the start of the playlist
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past the end of the playlist
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        // Check initial volume
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max (100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min (0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Check that the player still reports the non-zero volume value even when muted
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}