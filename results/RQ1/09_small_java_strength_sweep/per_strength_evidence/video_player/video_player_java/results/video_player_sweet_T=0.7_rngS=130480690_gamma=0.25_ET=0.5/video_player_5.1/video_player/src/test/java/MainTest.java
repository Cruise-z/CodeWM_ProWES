import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));

        // Initialize Player with the above playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainEntryPoint() {
        // Call the main method and observe its behavior
        Main.main(new String[]{});
        // No assertions needed here, we primarily care that the main method runs without exceptions
    }

    @Test
    void testPlayPauseStop() {
        // Verify initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from stopped state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause from playing state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop from paused state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Trying to play an empty playlist does nothing
        Main.Player emptyPlayer = new Main.Player(new Main.Playlist());
        emptyPlayer.play();
        assertEquals(Main.State.STOPPED, emptyPlayer.getState());
    }

    @Test
    void testTickDrivenProgression() {
        // Verify initial position is 0
        assertEquals(0, player.getPositionMs());

        // Advance 2 seconds
        player.play();
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Advance another 2.5 seconds
        player.tick(2500);
        assertEquals(4000, player.getPositionMs()); // Position reaches track duration

        // Verify current track is first track until it advances automatically due to track finish
        assertEquals(playlist.get(0), player.getCurrentTrack());

        // Advance another millisecond to trigger track finish behavior
        player.tick(1);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(4000, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testSeekBounds() {
        // Seek within the valid range and verify clamping behavior
        player.play();
        long seek1 = player.seek(2000);
        assertEquals(2000, seek1);

        // Seek outside the valid range and verify clamping behavior
        long seek2 = player.seek(6000);
        assertEquals(4000, seek2); // Seek gets clamped to track duration

        long seek3 = player.seek(-1000);
        assertEquals(0, seek3); // Seek gets clamped to 0
    }

    @Test
    void testNextPreviousTrackNavigation() {
        // Verify initial current index is 0
        assertEquals(0, player.getCurrentIndex());

        // Navigate to track 2
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to track 1
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past playlist boundary
        assertFalse(player.previous()); // No effect because current index was already zero
        assertFalse(player.next()); // No effect because current index was at the last track, which is reached but won't go over size()

        // Verify navigation behavior with empty playlist
        Main.Player emptyPlayer = new Main.Player(new Main.Playlist());
        assertFalse(emptyPlayer.next());
        assertFalse(emptyPlayer.previous());
    }

    @Test
    void testVolumeControlMuteUnmute() {
        // Verify initial volume is 100 and un-muted
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Increase volume above max and observe clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min and observe clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute player; volume is lowered
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume above max when muted
        player.setVolume(200);
        assertFalse(player.isMuted());
        assertEquals(200, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Restore to 60 and re-mute player; verify lower effective volume is applied correctly
        player.setVolume(60);
        assertFalse(player.isMuted());
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player; verify effective volume is no longer lowered
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }
}